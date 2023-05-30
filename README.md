# Project Name: <br> Student Management System

*This is a progressing project made for Admins and Admin Trainees to control and manage students*

### This project is made by <br>

**ID**: 0145028-13 <br>
**Name**: Ransford Addai <br>
**Email**: ransford.addai@student.kdg.be <br>
**Course**: Programming 5 <br>
**Git Repository**: https://gitlab.com/kdg-ti/programming-5/projects-22-23/ransford.addai/programming-5 <br>
**Landing Page**:http://localhost:8081<br>
**[javadoc](src/main/resources/static/javadoc/index.html)** documentation

## Postgres Database Setup

In order to successfully set up the database on your system, you need:

* Docker (docker daemon needs to be running)

The application uses a PostgreSQL database that can be set up as a Docker container. Run
the `Dockerfile` and make sure to map PostgreSQL/container port 5432 to host **port 5434**.
As you can see in `application.properties`, the Spring Boot application connects to DB port 5433.
This is because you may be running a real PostgreSQL on your system on port 5432 (as I do).

Once the DB is up and running, you can start the Spring Boot application. No Spring profile
has been set up.

#### Commands

From the project root, create the docker image. It can be created from the `Dockerfile`:

```shell
docker build -t "student_project_image:Dockerfile" .
```

Next, create a container. Here, I'm mapping the container's port 5432 to the host's port
5456 (since 5432 is already occupied on my machine). I'm giving the container
the name `student_project_container`:

```shell
docker create --name student_project_container -p 5456:5432 student_project_image:Dockerfile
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

<br>

## Domain explanation

3 main entities

* Student
* Course
* Group

**ManyToMany Relationship**

* Student can enroll in multiple courses.
* Course can have a zero and/or list of students.

**OneToMany Relationship**

* A Student is allowed to join at most one group at a time.
* A group can have many students

<img src="src/main/resources/static/images/uml-diagram.png" alt="uml domain model" width="671"/>

## Profiles and How to Run

profiles

- Spring data

sdk

- JDK 17

database

- postgres
    - main
        - database name : sms_academy
        - database password: Student_1234

    - test
        - database name : sms_academy_test
        - database password: Student_1234

#note

1. Create a postgres database with the name sms_academy and set the password to "Student_1234" .<br>
   If you want to use and existing database change the database
   name and password to your existing database name and password in the application.properties file in the resource
   folder

### Week 1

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

## WEEK 2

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

## WEEK 3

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

Response - 403 Forbidden
<p>This is forbidden between the user accessing the api has no legal access since he is a STUDENT and post request can be
made by ADMIN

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

## WEEK 4

##### Response: 403

This is a forbidden error. <br>
In this application students are not allow to make POST request
if students or non-admins try making a POST i simply show a warning message

<p>
User for testing <br>
Note that the passwords of our users are encrypted  in our database

    Username      Password        Role  

    admin          admin          ADMIN
    admin1         admin12        ADMIN
    john_doe       john123        STUDENT
    bob_smith      bob123         STUDENT

## WEEK 5 && WEEK 6

## Testing the Application

- test database postgres
    - database name : sms_academy_test
    - database password: Student_1234

required profiles to run test

controllers - controller-test
services - service-test
repository - repository-test

example <b>
when running a CourseControllerTest<br>
the active profile in the application.properties should be<br>
spring.profiles.active=spring-data, controller-test
`./gradlew test -D  spring.profiles.active=spring-data, controller-test`

spring-data is the profile in the main but since the application.properties in the test/resource folder overrides the
one in the main
you have you to add it to successfully rest all tests

## WEEK 7

### code coverage.

<img src="src/main/resources/static/images/Screenshot 2023-05-07 at 12.01.44.png" alt="uml domain model" width="671"/>

### Mocking tests && 'verify' tests

- CoursesControllerUnitTest
- CourseServiceUnitTest

### Role verification tests

- CoursesControllerUnitTest

On commandline: <br>
`./gradlew build`  to build the project.<br>

`./gradlew check`  to run the project. <br>
Landing page`http://localhost:8081`

