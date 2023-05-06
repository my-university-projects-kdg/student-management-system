INSERT INTO groups(name, seats)
VALUES ('Team 1', 3),
       ('Team 2', 5),
       ('Team 3', 4),
       ('Team 4', 6);

INSERT INTO users (username, password, role)
VALUES
    ('john_doe', '$2a$10$..7NCrdDDSuf.LWNFKeF.OFp/zTkoysz1eQ5CXlYQfAp53x0ozwtq', 'STUDENT'),
       ('jane_doe', '$2a$10$TKY5y89wW/e9FHpg94q9puSbo5AiHjuojAHYLeNRNZYBnjFoe2n3S', 'STUDENT'),
       ('bob_smith', '$2a$10$ppkZ.7sOMaRekOniDKUvre6DxdvA3gsPE9NY12w/sP8zRkQ/5N38.', 'STUDENT'),
       ('alice_johnson', '$2a$10$wri3v77kBYzqPmLfXlogHu0JH1QwmgyEp.ZBAOdoD3Jo4pVOS6a.O', 'STUDENT'),
       ('mike_brown', '$2a$10$swFcH7tbhH7K73i2x3dIX.ndOY3NBxvXmhlniMd8huIdgomYGj9QO', 'STUDENT'),
       ('karen_davis', '$2a$10$bfAfgTy8J.R6a26es28e0u/5DXaIb/6eQCoyA.O9B5T1WqSJ/4SB2', 'STUDENT'),
       ('tom_wilson', '$2a$10$EsGaMwDQ032jgTvMvfeRD.qbxWOT.6hOrjApS7oRwEeg3iMsV3epy', 'STUDENT'),
       ('lisa_clark', '$2a$10$V8BdKPXn/26QflFLRpJVpOFLtJ3QZ5hmEAK8IkolvP5yYFU5abA3y', 'STUDENT'),
       ('james_taylor', '$2a$10$B3HwugQOlrRdawfbv/4SleySJUXzpoif54xQadOI9gZhTC7bf/CMS', 'STUDENT'),
       ('emily_jones', '$2a$10$7Ktc4TzrfvXyOMBFJjX9WeN9zApEaMz95agaQxLLahR7fT3yONqbK', 'STUDENT'),
       ('peter_lee', '$2a$10$KMIwgp5c5ejOpzFRgVT.r.wBSctjA1A1/G33MP.6sPQvjXZdEZOvW', 'STUDENT'),
       ('samantha_chen', '$2a$10$UqA3pCmmmghp2mqAKgjHMeAW0T.cRt3F4qINKXY5m8ljCqa3zK9eK', 'STUDENT'),
       ('david_wang', '$2a$10$MuzaHi72Kyr9kn13.w5hUO4JgG1ztoZ5BezYtty0bmmhggKU5avCu', 'STUDENT'),
       ('megan_nguyen', '$2a$10$HqwbbHo617ka9Ep0fIzoZOa9d04kcCOGZ1vZqw6qjEnnMiZenHa.O', 'STUDENT'),
       ('alex_garcia', '$2a$10$.JjXe16IHM.SqLcNryslwe/3jMKIO.aABset3wmC12VJgzD9BjCc6', 'STUDENT'),
       ('sophia_lopez', '$2a$10$RoJa8HFF52gekAXFUVHsmuS9PNXXn14QFdAHgKSF0A6lJFTDBRLJO', 'STUDENT'),
       ('jason_perez', '$2a$10$FC5HOYSYmK/91b7spNaj/.7Ure4t7i8kZ4pTQo2xL.eA3CpuUSVKK', 'STUDENT'),
       ('isabella_gonzalez', '$2a$10$kb/nA0BpK4Nh3jWzkNlJZu6kRk8uwqHsTJMSXfKqEXMfTfrXu5E4i', 'STUDENT'),
       ('ethan_rodriguez', '$2a$10$RI9RFJ6UeZ1W6Gx9dOgto.GAWrl6SS/oYXCg3yrjeJwvm8oez9FOq', 'STUDENT'),
       ('avery_torres', '$2a$10$SQy66.vHNhr5DcEZPsFtK.qHLw6pRV8bI3d5/agfjtf9vOSpPPgXO', 'STUDENT');


-- INSERT INTO students (firstname, lastname, gender, birthdate, email, group_id)
-- VALUES ('John', 'Doe', 'MALE', '2000-01-01', 'john.doe@example.com', 1),
--        ('Jane', 'Doe', 'FEMALE', '2001-02-02', 'jane.doe@example.com', 1),
--        ('Bob', 'Smith', 'MALE', '2002-03-03', 'bob.smith@example.com', 1),
--        ('Alice', 'Johnson', 'FEMALE', '2003-04-04', 'alice.johnson@example.com', 1),
--        ('Mike', 'Brown', 'MALE', '2004-05-05', 'mike.brown@example.com', 1),
--        ('Karen', 'Davis', 'FEMALE', '2005-06-06', 'karen.davis@example.com', 2),
--        ('Tom', 'Wilson', 'MALE', '2006-07-07', 'tom.wilson@example.com', 2),
--        ('Lisa', 'Clark', 'FEMALE', '2007-08-08', 'lisa.clark@example.com', 2),
--        ('James', 'Taylor', 'MALE', '2008-09-09', 'james.taylor@example.com', 2),
--        ('Emily', 'Jones', 'FEMALE', '2009-10-10', 'emily.jones@example.com', 2),
--        ('Peter', 'Lee', 'MALE', '2010-11-11', 'peter.lee@example.com', 3),
--        ('Samantha', 'Chen', 'FEMALE', '2011-12-12', 'samantha.chen@example.com', 3),
--        ('David', 'Wang', 'MALE', '2012-01-13', 'david.wang@example.com', 3),
--        ('Megan', 'Nguyen', 'FEMALE', '2013-02-14', 'megan.nguyen@example.com', 3),
--        ('Alex', 'Garcia', 'MALE', '2014-03-15', 'alex.garcia@example.com', 3),
--        ('Sophia', 'Lopez', 'FEMALE', '2015-04-16', 'sophia.lopez@example.com', 4),
--        ('Jason', 'Perez', 'MALE', '2016-05-17', 'jason.perez@example.com', 4),
--        ('Isabella', 'Gonzalez', 'FEMALE', '2017-06-18', 'isabella.gonzalez@example.com', 4),
--        ('Ethan', 'Rodriguez', 'MALE', '2018-07-19', 'ethan.rodriguez@example.com', 4),
--        ('Avery', 'Torres', 'FEMALE', '2019-08-20', 'avery.torres@example.com', 4);

INSERT INTO students (firstname, lastname, gender, birthdate, email, group_id, user_id)
VALUES ('John', 'Doe', 'MALE', '2000-01-01', 'john.doe@example.com', null, 1),
       ('Jane', 'Doe', 'FEMALE', '2001-02-02', 'jane.doe@example.com', null, 2),
       ('Bob', 'Smith', 'MALE', '2002-03-03', 'bob.smith@example.com', 1, 3),
       ('Alice', 'Johnson', 'FEMALE', '2003-04-04', 'alice.johnson@example.com', 1, 4),
       ('Mike', 'Brown', 'MALE', '2004-05-05', 'mike.brown@example.com', 1, 5),
       ('Karen', 'Davis', 'FEMALE', '2005-06-06', 'karen.davis@example.com', 2, 6),
       ('Tom', 'Wilson', 'MALE', '2006-07-07', 'tom.wilson@example.com', 2, 7),
       ('Lisa', 'Clark', 'FEMALE', '2007-08-08', 'lisa.clark@example.com', 2, 8),
       ('James', 'Taylor', 'MALE', '2008-09-09', 'james.taylor@example.com', 2, 9),
       ('Emily', 'Jones', 'FEMALE', '2009-10-10', 'emily.jones@example.com', 2, 10),
       ('Peter', 'Lee', 'MALE', '2010-11-11', 'peter.lee@example.com', 3, 11),
       ('Samantha', 'Chen', 'FEMALE', '2011-12-12', 'samantha.chen@example.com', 3, 12),
       ('David', 'Wang', 'MALE', '2012-01-13', 'david.wang@example.com', 3, 13),
       ('Megan', 'Nguyen', 'FEMALE', '2013-02-14', 'megan.nguyen@example.com', 3, 14),
       ('Alex', 'Garcia', 'MALE', '2014-03-15', 'alex.garcia@example.com', 3, 15),
       ('Sophia', 'Lopez', 'FEMALE', '2015-04-16', 'sophia.lopez@example.com', 4, 16),
       ('Jason', 'Perez', 'MALE', '2016-05-17', 'jason.perez@example.com', 4, 17),
       ('Isabella', 'Gonzalez', 'FEMALE', '2017-06-18', 'isabella.gonzalez@example.com', 4, 18),
       ('Ethan', 'Rodriguez', 'MALE', '2018-07-19', 'ethan.rodriguez@example.com', 4, 19),
       ('Avery', 'Torres', 'FEMALE', '2019-08-20', 'avery.torres@example.com', 4, 20);

INSERT INTO courses(name, description)
VALUES ('Web Development', 'Introduction to HTML/CSS/JavaScript/PHP'),
       ('Python for Data Science', 'Introduction to Pandas/Numpy/Scikit-learn'),
       ('Machine Learning', 'Introduction to Supervised/Unsupervised Learning/Neural Networks'),
       ('Cloud Computing', 'Introduction to AWS/Azure/GCP/DevOps'),
       ('Cybersecurity', 'Introduction to Penetration Testing/Ethical Hacking'),
       ('Data Visualization', 'Introduction to Tableau/Power BI/D3.js'),
       ('Blockchain', 'Introduction to Ethereum/Smart Contracts/Distributed Ledgers'),
       ('Agile Development', 'Introduction to Scrum/Kanban/Lean'),
       ('Game Development', 'Introduction to Unity/Unreal Engine/Game Design'),
       ('Digital Marketing', 'Introduction to SEO/SEM/Social Media Marketing'),
       ('UI/UX Design', 'Introduction to User Research/Wireframing/Prototyping'),
       ('Robotics', 'Introduction to ROS/Arduino/Raspberry Pi'),
       ('Artificial Intelligence Ethics', 'Introduction to Bias/Fairness/Transparency/Accountability'),
       ('Introduction to Programming', 'Learn the basics of programming with this introductory course.'),
       ('Web Development 101', 'Get started with web development and learn HTML, CSS, and JavaScript.'),
       ('Java Fundamentals', 'Learn the fundamentals of Java programming language.'),
       ('Mobile App Development',
        'Get started with mobile app development and learn how to build iOS and Android apps.'),
       ('Machine Learning with Python', 'Learn how to build and train machine learning models using Python.'),
       ('Web Design Principles',
        'Learn about the principles of web design and how to create effective and visually appealing websites.'),
       ('Database Design and Development', 'Learn about database design and development and how to use SQL.'),
       ('Software Engineering Best Practices',
        'Learn about software engineering best practices and how to write clean and maintainable code.'),
       ('Introduction to Python', 'Learn the fundamentals of Python programming'),
       ('Web Development with React', 'Build modern web applications with React'),
       ('Data Structures and Algorithms', 'Explore essential data structures and algorithms'),
       ('Machine Learning 101', 'An introduction to machine learning techniques'),
       ('Database Design and SQL', 'Design efficient databases and write SQL queries'),
       ('JavaScript for Beginners', 'Get started with JavaScript programming'),
       ('Artificial Intelligence Fundamentals', 'Learn the basics of AI and its applications'),
       ('Mobile App Development with Flutter', 'Build cross-platform mobile apps with Flutter');


INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (1, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (1, 3);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (2, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (2, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (3, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (3, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (4, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (4, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (5, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (5, 3);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (6, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (6, 3);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (7, 1);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (7, 2);
INSERT INTO students_courses (STUDENT_ID, COURSE_ID)
VALUES (7, 4);

