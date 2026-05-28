INSERT INTO patient_tbl (name, date, email, gender, blood_group)
VALUES
    ('Mayank', '2002-05-10', 'mayank@gmail.com', 'Male', 'B_POSITIVE'),
    ('Rahul', '1998-08-15', 'rahul@gmail.com', 'Male', 'O_NEGATIVE'),
    ('Priya', '2001-03-22', 'priya@gmail.com', 'Female', 'B_POSITIVE'),
    ('Ankita', '1999-11-05', 'ankita@gmail.com', 'Female', 'AB_NEGATIVE'),
    ('Rohit', '2000-07-30', 'rohit@gmail.com', 'Male', 'O_POSITIVE');

INSERT INTO doctor (name, specialization, email) VALUES
         ('Rahul Sharma', 'Cardiologist', 'rahul@gmail.com'),
         ('Anita Verma', 'Dermatologist', 'anita@gmail.com'),
         ('Vikas Singh', 'Neurologist', 'vikas@gmail.com');

INSERT INTO user (id, username, password, provider_id, provider_type)
VALUES (1, 'mayank', 'pass', NULL, NULL);

INSERT INTO user (id, username, password, provider_id, provider_type)
VALUES (2, 'rahul', '$2a$10$defxyzencodedpassword', NULL, NULL);

INSERT INTO user (id, username, password, provider_id, provider_type)
VALUES (3, 'priya', '$2a$10$ghixyzencodedpassword', NULL, NULL);
