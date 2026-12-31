# Java Software Testing & Validation

A portfolio edition of James (JJ) Hatzibiros's 2024 software testing coursework, organized and reviewed in December 2026 with AI-assisted cleanup. Implements three small in-memory services and tests their requirements using Java and JUnit 5.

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

The Maven build and GitHub Actions workflow run the JUnit suite. The six implementation classes compiled locally with Java 21 targeting Java 17 syntax/bytecode, and an independent service smoke check passed. The full JUnit suite has not yet been run locally because Maven and the JUnit dependencies are unavailable in the review environment. Check the repository's Actions tab for actual workflow results.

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

## Portfolio review notes

The original classes and tests are the basis of this project. The December 2026 review reorganized them into a standard Maven project, added continuous test automation, strengthened some validation checks, and added a separate regression test class. For example, the task and contact services now validate the entire proposed update before replacing a record, rather than leaving partially updated records when a later field is invalid. The appointment date is defensively copied to preserve its validated state.

This is a learning project, not production software: the services store data in memory and do not use a database, network, or external APIs. The test suite is not an exhaustive coverage or regulatory validation claim. Original coursework is retained separately.
