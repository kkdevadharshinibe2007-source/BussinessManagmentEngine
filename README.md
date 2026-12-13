
@'
# Business Management Engine

## Project Overview

Business Management Engine is a Core Java application developed to manage employee information, departments, salaries, and employee skills.

## Technologies Used

- Java 17
- Apache Maven
- JUnit 5
- Git and GitHub
- VS Code

## Features

- Add and manage employees
- Support full-time and contract employees
- Calculate employee salaries using polymorphism
- Search employees using employee ID
- Filter employees by department
- Sort employees by salary
- Count employees by department
- Store unique employee skills
- Generate employee summaries using Java records
- Handle errors using custom exceptions

## Java Concepts Implemented

- Encapsulation
- Inheritance
- Abstraction
- Polymorphism
- Java Records
- List, Set, and Map collections
- Generics
- Streams and Lambda expressions
- Custom checked and unchecked exceptions
- JUnit 5 unit testing

## How to Run

### Run unit tests

```bash
mvn clean test
```

### Build the project

```bash
mvn clean package
```

### Run the application

```bash
java -cp target/classes com.business.Main
```

## Testing

JUnit 5 is used to test employee creation, salary validation, duplicate employee IDs, employee searching, sorting, department filtering, and unique skills.

## Author

Deva
'@ | Set-Content -Encoding UTF8 README.md
