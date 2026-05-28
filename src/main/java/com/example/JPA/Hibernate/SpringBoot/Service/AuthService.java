package com.example.JPA.Hibernate.SpringBoot.Service;

import com.example.JPA.Hibernate.SpringBoot.Respository.PatientRepository;
import com.example.JPA.Hibernate.SpringBoot.Respository.UserRepository;
import com.example.JPA.Hibernate.SpringBoot.Security.AuthUtil;
import com.example.JPA.Hibernate.SpringBoot.dto.LoginRequestDto;
import com.example.JPA.Hibernate.SpringBoot.dto.LoginResponsedto;
import com.example.JPA.Hibernate.SpringBoot.dto.SignupRequestDto;
import com.example.JPA.Hibernate.SpringBoot.dto.SignupResponsedto;
import com.example.JPA.Hibernate.SpringBoot.entity.User;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import com.example.JPA.Hibernate.SpringBoot.entity.type.AuthProviderType;
import com.example.JPA.Hibernate.SpringBoot.entity.type.RoleType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;


    private final AuthenticationManager authenticationManager;

    public LoginResponsedto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);
        return new LoginResponsedto(token,user.getId());

    }
      @Transactional
      public User signupinternal(SignupRequestDto signUpdto,AuthProviderType authProviderType, String providerTd){
          User user = userRepository.findByUsername(signUpdto.getUsername()).orElse(null);
          if(user != null) throw new IllegalArgumentException("user already exist");

          Set<RoleType> roles = signUpdto.getRoles();
          if (roles == null || roles.isEmpty()) {
              roles = Set.of(RoleType.PATIENT);
          } else {
              roles = new HashSet<>(roles);
          }

          String password = null;
          if(authProviderType == AuthProviderType.EMAIL){
              password = passwordEncoder.encode(signUpdto.getPassword());
          }

         user =  userRepository.save(User.builder()
                  .username(signUpdto.getUsername())
                         .providerId(providerTd)
                         .providerType(authProviderType)
                         .password(password)
                         .roles(roles)
                  .build()
          );

          patient patientt = patient.builder()
                  .name(signUpdto.getName())
                  .email(signUpdto.getUsername())
                  .user(user)
                  .build();
          patientRepository.save(patientt);
         return user;
      }

      // login controller
    public SignupResponsedto signup(SignupRequestDto signUpdto) {
       User user = signupinternal(signUpdto,AuthProviderType.EMAIL, null);

        return new SignupResponsedto(user.getId(),user.getUsername());
    }



    @Transactional
    public ResponseEntity<LoginResponsedto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId) {
        // fetch providertype and providerId
        // save the provider type and provider info with user
        // if the user has an account: directly login
        // otherwise signup and then login
        AuthProviderType providerType = authUtil.findProviderTypeByRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOauth2User(oAuth2User,registrationId);

        User user = userRepository.findByProviderIdAndProviderType(providerId,providerType).orElse(null);
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        // gettting loggedin user from securitycontext holder
//        User user1 = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


        User emailUser = userRepository.findByUsername(email).orElse(null);

        if(emailUser == null && user == null){
            // signup
            String username = authUtil.determineUsernameFromoAuth2User(oAuth2User, registrationId, providerId);
           user = signupinternal(new SignupRequestDto(username,null,name,Set.of(RoleType.PATIENT)),providerType,providerId);
        } else if(user != null ){
            if(email != null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }else {
            // user=null && emailuser != null
            throw new BadCredentialsException("this is already registered with email {} "+ email);
        }

        LoginResponsedto loginResponsedto = new LoginResponsedto(authUtil.generateAccessToken(user),user.getId());
        return ResponseEntity.ok(loginResponsedto);




    }
}
