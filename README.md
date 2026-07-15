# Survey & Test Management System

A console-based Survey and Test Management System developed in Java. The application demonstrates object-oriented design principles by allowing users to create, manage, complete, and evaluate surveys and tests composed of multiple question types.

## Features

- Create and modify surveys
- Create tests with answer keys
- Save and load surveys/tests using Java serialization
- Complete surveys and tests
- Store multiple response sets for each survey
- Tabulate collected responses
- Grade tests against correct answers
- Validate user input for different response types

## Supported Question Types

- Multiple Choice
- True / False
- Matching
- Essay
- Short Answer
- Valid Date

## Technologies

- Java
- Gradle
- Object-Oriented Programming
- Java Serialization
- Collections Framework
- Git
- GitLab CI/CD

## Object-Oriented Design

This project emphasizes core object-oriented programming concepts, including:

- Inheritance
- Polymorphism
- Abstraction
- Encapsulation

An abstract `Question` class serves as the foundation for multiple specialized question types, while the `Test` class extends the functionality of `Survey` to support answer keys and grading.

## Project Structure

- `Driver` – Application controller and menu navigation
- `Survey` – Core survey management
- `Test` – Extends Survey with grading functionality
- `Question` – Abstract base class for all question types
- `ResponseSet` – Stores an individual participant's responses
- `SerializationHelper` – Handles saving and loading application data
