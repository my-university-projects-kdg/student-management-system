# Student Management System

Welcome to the Student Platform Project, a comprehensive web application developed using Spring Boot,
Spring Security, Hibernate, Spring Data JPA, Websocket, PostgreSQL, Thymeleaf, Node modules and JavaScript.
This platform facilitates seamless interaction among students, admins, and admin-trainers,
empowering them with role-specific functionalities to manage courses, students and their groups effectively.

## About the Author

- **ID**: 0145028-13
- **Name**: Ransford Addai
- **Email**: ransford.addai@student.kdg.be
- **Course**: Programming 5
- **Git Repository**: [Project Repository](https://gitlab.com/kdg-ti/programming-5/projects-22-23/ransford.addai/programming-5)
- **Landing Page**: [Access the Application](http://localhost:8081)
- **[javadoc](src/main/resources/static/javadoc/index.html)** documentation

## Table of Contents

- [Features](#features)
- [Roles and Permissions](#roles-and-permissions)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
    - [Domain Explanation](#domain-explanation)
    - [Prerequisites](#prerequisites)
    - [Postgres Database Setup](#postgres-database-setup)
    - [Installation](#installation)
- [Usage](#usage)
- [License](#license)

## Features

- **Role-based Access Control:** The Student Platform Project employs a robust role-based access control system,
  catering to three distinct roles: student, admin, and admin-trainer. This ensures that each user has access only to
  the functionalities relevant to their responsibilities.


- **Personalized Student Resources:** Students can exclusively access their individual resources such as course
  materials and progress records. The platform enforces privacy by disallowing the viewing of information pertaining to
  other students.


- **Admin Empowerment:** Admins wield comprehensive control over student and course management. With the ability to add,
  edit, and delete students and courses, admins streamline administrative tasks.


- **Admin-Trainer Collaboration:** Admin-trainers can view essential student and course information, without being
  granted write permissions. This facilitates collaboration without compromising data integrity.


- **Real-time Notifications:** Leveraging the power of Websocket technology, the platform delivers real-time
  notifications. Messages are intelligently stored in the database when the intended recipient is offline, ensuring
  timely communication upon reconnection.

## Roles and Permissions

1. **Student:** As a student, you'll have access to resources tailored to your academic journey. This includes course
   materials, notifications of courses you have requested to enrolled in, and personalized information. You won't be
   able to access data related to other
   students.

2. **Admin:** Admins wield authority over critical administrative functions. You can create, modify, and delete both
   student, course, and groups records, streamlining the management process.

3. **Admin-Trainer:** This role is designed for trainers who require insight into student and course details for
   training purposes. While you can access this data, you are not authorized to make any modifications.

## Technologies Used

- **Spring Boot:** For rapid application development and ease of configuration.
- **Spring Security:** Ensuring secure authentication and authorization.
- **Hibernate:** Object-relational mapping for efficient database interactions.
- **Spring Data JPA:** Simplifying database operations through higher-level abstractions.
- **Websocket:** Facilitating real-time communication and notifications.
- **PostgreSQL:** A robust relational database management system.
- **Thymeleaf:** Enabling dynamic server-side HTML templating.
- **JavaScript:** Enhancing user experience with client-side scripting.

## Getting Started

### Domain Explanation

In the Student Management System, the core domain is defined by three main entities:
- *Student*
- *Course* 
- *Group*

#### Many-to-Many Relationship: Student and Course

Students and courses share a dynamic relationship that supports flexible enrollment:

- Students have the ability to enroll in multiple courses, adapting their academic journey to their interests and goals.
- Courses, on the other hand, can accommodate a variable number of students, offering a rich and diverse learning environment.

#### One-to-Many Relationship: Student and Group

The application also introduces a one-to-many relationship between students and groups:

- Each student has the opportunity to join one group at a time, fostering a sense of community and collaboration.
- Groups, in turn, can include multiple students, facilitating effective teamwork and shared learning experiences.

This intricate network of relationships forms the backbone of the Student Management System, empowering students, courses, and groups to interact seamlessly and cohesively.


### Prerequisites

- Java JDK
- Gradle
- Node.js and npm
- PostgreSQL database server or Docker Daemon

### Postgres Database Setup

In order to successfully set up the database on your system, you need Docker (docker daemon needs to be running).
The application uses a PostgreSQL database that can be set up as a Docker container.
<br>
Follow these steps:

1. Run the `Dockerfile` and make sure to map PostgreSQL/container port 5432 to host **port 5456**. The Spring Boot
   application connects to the DB port 5456 in `application.properties`, assuming you may have a real PostgreSQL running
   on your system on port 5432.
2. From the project root, create the Docker image using the following command:

Next, create a container. Here, I'm mapping the container's port 5432 to the host's port
5456 (since 5432 is already occupied on my machine). I'm giving the container
the name `student_project_container`:

```shell
docker create --name student_project_container -p 5456:5432 student_project_image:Dockerfile.postgresql
```

start the container :

```shell
docker  start  student_project_container
```

Optional: enable auto-start for this container:

```shell
docker update --restart unless-stopped  student_project_container
```

stop the container :

```shell
docker stop student_project_container

```

### Installation

1. Clone the repository:
   ```sh
    git clone https://gitlab.com/kdg-ti/programming-5/projects-22-23/ransford.addai/programming-5.git
   ```

2. Configure the database settings:
    - Open `application.properties`.
    - Replace the placeholders with your PostgreSQL database details.

3. Build and run the application using Gradle:
   ```sh
    ./gradlew bootRun
   ``` 

### Running Test on the Application

To test the application, follow these steps:

1. Set up the test database for PostgreSQL:
    - Database name: sms_academy_test
    - Database password: Student_1234

2. Run the integration and junit test using the command below
```sh
    ./gradlew check
```

## Usage

User accounts for testing purposes:

- **Note:** The passwords of our users are encrypted in our database.

| Username  | Password | Role    |
|-----------|----------|---------|
| admin     | admin    | ADMIN   |
| admin1    | admin12  | ADMIN   |
| john_doe  | john123  | STUDENT |
| bob_smith | bob123   | STUDENT |

Follow these steps to use the application:

1. Access the application through the provided [URL](http://localhost:8081).

2. Use your role-specific credentials to log in.

3. Navigate the platform based on your assigned permissions.

## License
This project is licensed under the MIT License and reflects the knowledge and skills imparted by Lars Willemsons of Karel De Grote Hogeschool.



### Retrieving a course record

GET http://localhost:8080/api/courses/1
Accept: application/json

#### Response: 200 OK

    HTTP/1.1 200
    Content-Type: application/json
    Transfer-Encoding: chunked
    Date: Sat, 25 Feb 2023 13:41:14 GMT
    Keep-Alive: timeout=60
    Connection: keep-alive
    
    {
    "id": 1,
    "name": "C Programming",
    "description": "Working with Arduino",
    "registrationDate": "2023-02-25",
    "students": [
    {
    "id": 3,
    "firstName": "Joe",
    "lastName": "Martens",
    "gender": "MALE",
    "birthdate": "2000-06-04",
    "email": "mart@gmail.com"
    }
    ]}

#### Response: 404 OK

    HTTP/1.1 404
    Content-Length: 0
    Date: Sat, 25 Feb 2023 13:44:17 GMT
    Keep-Alive: timeout=60
    Connection: keep-alive
    
    <Response body is empty>

#### Search Courses -Response:  OK 200

> GET http://localhost:8080/api/courses/search?searchValue=java <br>
> headers: {
> Accept: "application/json"
> }

    [
        {
            "id":1,
                "name":"Java Fundamentals",
                "description":"A beginner's guide to Java programming",
                "registrationDate":"2023-23-01",
                "students": 
                    [
            {
                "id":1,
                    "firstName":"John",
                    "lastName":"Doe",
                    "email":"johndoe@example.com"
            },
            {
                "id":2,
                    "firstName":"Jane",
                    "lastName":"Doe",
                    "email":"janedoe@example.com"
            }
                     ]
        },
    
        {
            "id":2,
                "name":"Advanced Java",
                "description":"An in-depth study of Java programming",
                "registrationDate":"2023-23-01",
                "students": [
            {
                "id":1,
                    "firstName":"John",
                    "lastName":"Doe",
                    "email":"johndoe@example.com"
            },
            {
                "id":3,
                    "firstName":"Bob",
                    "lastName":"Smith",
                    "email":"bobsmith@example.com"
            }
            ]
        }
    ]

#### Search Courses -Response:  NO_CONTENT 204

     HTTP/1.1 204
    <Response body is empty>    



Add new course
<p>Request</p>

    POST http://localhost:8080/api/courses
    Accept: application/json
    Content-Type: application/json
    {
    "name": "programming 5",
    "description": "advanced programming"
    
    }

Response - 200 OK



GET request that accepts only JSON<br>
GET http://localhost:8080/courses?format=json <br>
Accept: application/json

GET request that accepts only XML <br>
GET http://localhost:8080/courses?format=xml <br>
Accept: application/xml

#### Add new course

<p>Request</p>

    POST http://localhost:8080/api/courses
    Accept: application/json
    Content-Type: application/json
    Cookie: JSESSIONID=D5D189BF1FD435424605263EBC21A677
    X-CSRF-TOKEN: 382e9159-8f6a-4f34-a401-fc01728bb451
    
    {
    "name": "programming 5",
    "description": "advanced programming"
    
    }

```java
HTTP/1.1 403
        X-Content-Type-Options:nosniff
        X-XSS-Protection:1;mode=block
        Cache-Control:no-cache,no-store,max-age=0,must-revalidate
        Pragma:no-cache
        Expires:0
        X-Frame-Options:DENY
        Content-Type:application/json
        Transfer-Encoding:chunked
        Date:Fri,24Mar 2023 23:33:43GMT
        Keep-Alive:timeout=60
        Connection:keep-alive

        {
        "timestamp":"2023-03-24T23:33:43.280+00:00",
        "status":403,
        "error":"Forbidden",
        "path":"/api/courses"
        }
```

### code coverage.

<img src="src/main/resources/static/images/Screenshot 2023-05-07 at 12.01.44.png" alt="uml domain model" width="671"/>

### Mocking tests && 'verify' tests

- CoursesControllerUnitTest
- CourseServiceUnitTest

### Role verification tests

- CoursesControllerUnitTest
