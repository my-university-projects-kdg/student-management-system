INSERT INTO groups(name, seats)
VALUES ('Team 1', 3),
       ('Team 2', 5),
       ('Team 3', 4),
       ('Team 4', 6);


INSERT INTO users (username, password, role)
VALUES ('john_doe', '$2a$10$..7NCrdDDSuf.LWNFKeF.OFp/zTkoysz1eQ5CXlYQfAp53x0ozwtq', 'STUDENT'),
       ('jane_doe', '$2a$10$TKY5y89wW/e9FHpg94q9puSbo5AiHjuojAHYLeNRNZYBnjFoe2n3S', 'STUDENT'),
       ('bob_smith', '$2a$10$ppkZ.7sOMaRekOniDKUvre6DxdvA3gsPE9NY12w/sP8zRkQ/5N38.', 'STUDENT'),
       ('alice_johnson', '$2a$10$wri3v77kBYzqPmLfXlogHu0JH1QwmgyEp.ZBAOdoD3Jo4pVOS6a.O', 'STUDENT'),
       ('avery_torres', '$2a$10$SQy66.vHNhr5DcEZPsFtK.qHLw6pRV8bI3d5/agfjtf9vOSpPPgXO', 'STUDENT');



INSERT INTO students (firstname, lastname, gender, birthdate, email, group_id, user_id)
VALUES ('John', 'Doe', 'MALE', '2000-01-01', 'john.doe@example.com', null, 1),
       ('Jane', 'Doe', 'FEMALE', '2001-02-02', 'jane.doe@example.com', null, 2),
       ('Bob', 'Smith', 'MALE', '2002-03-03', 'bob.smith@example.com', 1, 3),
       ('Alice', 'Johnson', 'FEMALE', '2003-04-04', 'alice.johnson@example.com', 1, 4),
       ('Mike', 'Brown', 'MALE', '2004-05-05', 'mike.brown@example.com', 1, 5);

INSERT INTO courses(name, description)
VALUES ('Web Development', 'Introduction to HTML/CSS/JavaScript/PHP'),
       ('Python for Data Science', 'Introduction to Pandas/Numpy/Scikit-learn'),
       ('Machine Learning', 'Introduction to Supervised/Unsupervised Learning/Neural Networks'),
       ('Cloud Computing', 'Introduction to AWS/Azure/GCP/DevOps'),
       ('Cybersecurity', 'Introduction to Penetration Testing/Ethical Hacking'),
       ('Data Visualization', 'Introduction to Tableau/Power BI/D3.js'),
       ('Mobile App Development with Flutter', 'Build cross-platform mobile apps with Flutter'),
       ('Catering', 'Build cross-platform mobile apps with Flutter');


INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (1, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (1, 3);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (2, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (3, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (3, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (4, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (4, 3);

