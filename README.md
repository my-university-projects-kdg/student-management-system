# Project Name: <br> Student Management System

*This is a progressing project made for Admins and Admin Trainees to control and manage students*

### This project is made by <br>

**ID**: 0145028-13 <br>
**Name**: Ransford Addai <br>
**Email**: ransford.addai@student.kdg.be <br>
**Course**: Programming 5 <br>
**Git Repository**: https://gitlab.com/nojar/student_project/-/tree/main/)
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

<img src="src/main/resources/static/uml-diagram.png" alt="uml domain model" width="671"/>

## Profiles

    -  Spring data

## SDK

- JDK 17

- H2 database (JdbcTemplate Repository)
- postgres ORM (JPA) repositories and Spring data)
    - database name : sms_academy
    - you can also change the database name to the prefer database name in the application.properties file but of course
      you must have it on locally
- [Courses](http://localhost:8080/courses)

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


## WEEK 2
PUT for updating the record course

##### Response: 403
This is a forbidden error. <br>
In this application students are not allow to make POST request 
if students or non-admins try making a POST i simply show a warning message 




