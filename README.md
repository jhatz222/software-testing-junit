# Java Software Testing & Validation

[![Java tests](https://github.com/jhatz222/software-testing-junit/actions/workflows/tests.yml/badge.svg)](https://github.com/jhatz222/software-testing-junit/actions/workflows/tests.yml)

A Java and JUnit 5 project originally developed for software testing coursework in 2024. It implements three in-memory services and tests their functional requirements and input validation. The portfolio version adds a standard Maven build, regression coverage, and continuous integration.

## What the project demonstrates

| Component | Behavior under test |
| --- | --- |
| Task / TaskService | Create, retrieve, update and delete; identifier and field lengths |
| Contact / ContactService | Contact CRUD, field validation, and duplicate identifiers |
| Appointment / AppointmentService | Add and remove appointments, future date validation, duplicate and missing identifiers |

The project includes **31 original test methods and 7 added regression tests**. They cover valid inputs, invalid inputs, maximum-length boundaries, duplicates, missing records, and failed updates.

## Run the suite

Requires JDK 17+ and Maven 3.8+.

```sh
mvn test
```

The Maven build and GitHub Actions workflow run the JUnit suite. **Verified:** GitHub Actions ran the complete Maven/JUnit suite with JDK 17: 38 tests passed, no failures, errors or skips ([CI run](https://github.com/jhatz222/software-testing-junit/actions/runs/52941698182)). The implementation also compiled locally and passed independent service smoke checks.

## Project structure

- [src/main/java](src/main/java): domain objects and in-memory services
- [src/test/java](src/test/java): JUnit 5 test classes
- [ValidationRegressionTest.java](src/test/java/ValidationRegressionTest.java): additional regression tests from the portfolio review
- [pom.xml](pom.xml): Maven build and test configuration

## Example: a negative test

```java
@Test
public void testAddDuplicateTask() {
    Task task1 = new Task("1", "TaskName1", "TaskDescription1");
    Task task2 = new Task("1", "TaskName2", "TaskDescription2");
    taskService.addTask(task1);
    assertFalse(taskService.addTask(task2));
}
```

The first task is added. The assertion verifies that a second task with the same identifier is rejected.

## Recent improvements

The December 2026 portfolio update builds on the original classes and tests, reorganizes the project into a standard Maven structure, adds continuous test automation, strengthens validation, and adds a separate regression test class. For example, the task and contact services now validate the entire proposed update before replacing a record, rather than leaving partially updated records when a later field is invalid. The appointment date is defensively copied to preserve its validated state.

This is a learning project, not production software: the services store data in memory and do not use a database, network, or external APIs. The test suite is not an exhaustive coverage or regulatory validation claim. The original coursework is retained separately. AI-assisted development tools were used during the portfolio revision.
