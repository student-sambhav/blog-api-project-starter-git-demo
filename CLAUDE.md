# CLAUDE.md

# Blog API Project

This is a Java Spring Boot REST API project.

## Tech Stack

* Java 21
* Spring Boot 3
* Maven
* REST API
* IntelliJ IDEA

## Coding Rules

* Modify ONLY the file I ask you to modify.
* Never create placeholder files.
* Never create temporary files.
* Never create review_results.txt.
* Never create script.js.
* Never create example files.
* Never modify pom.xml unless I explicitly ask.
* Never change package names.
* Never rename classes.

## Editing Rules

When I highlight code in IntelliJ:

* Modify ONLY the selected code.
* Do not edit any other method.
* Do not edit any other class.
* Do not create new files.

Before making edits, tell me:

* Which file will be modified.
* Which methods will be changed.

If the request is ambiguous, ask me instead of guessing.

## Spring Boot Guidelines

Prefer:

* Constructor Injection
* ResponseEntity
* Bean Validation (@Valid, @NotBlank, @NotNull)
* Exception Handling using @ControllerAdvice
* Clean REST APIs

Avoid:

* Field Injection
* Static mutable variables
* Duplicate code

## Code Style

* Keep methods under 30 lines whenever practical.
* Write readable code.
* Keep variable names meaningful.
* Add comments only if necessary.

## When fixing bugs

1. Explain the bug.
2. Explain the solution.
3. Show the diff.
4. Wait for confirmation before editing.

## Safety

Never create files outside this project.

Never generate:

* review_results.txt
* script.js
* temp files
* reports

Only modify project source files unless explicitly requested.

## Project Structure

Source:

src/main/java/com/embarkx/blogapi

Resources:

src/main/resources

Tests:

src/test

Main Class:

BlogApiApplication.java

Current Controller:

BlogController.java
