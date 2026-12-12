# OrangeHRM Automation Testing Project

## Project Overview

A Web UI Automation Testing Framework developed to validate the core functionalities of the OrangeHRM Open Source Demo application.

The framework is built using Selenium WebDriver, Java, TestNG, and Maven, following the Page Object Model (POM) design pattern to ensure code reusability, maintainability, and scalability.

The project includes positive, negative, validation, end-to-end, and UI test scenarios.

## Technologies and Tools

| Technology | Version / Details |
|---|---|
| Java | 17 (LTS) |
| Selenium WebDriver | 4.45.0 |
| TestNG | 7.12.0 |
| Maven | Build and Dependency Management |
| Jackson | 2.20.0 |
| Allure TestNG | 2.29.1 |
| AspectJ | 1.9.24 |
| Maven Surefire Plugin | 3.5.4 |
| IntelliJ IDEA | Development Environment |
| Git and GitHub | Version Control |

## Application Under Test

**Application:** OrangeHRM Open Source Demo

**URL:** https://opensource-demo.orangehrmlive.com/

## Automated Test Scenarios

The framework covers 11 automated test cases across five functional areas.

| Test ID | Test Scenario | Module |
|---|---|---|
| TC01 | Login with valid credentials | Login |
| TC02 | Login with invalid credentials | Login |
| TC03 | Login with empty fields | Login |
| TC04 | Search for an existing employee | PIM |
| TC05 | Search for a non-existing employee | PIM |
| TC06 | Verify Add Employee page | PIM |
| TC07 | Add employee with missing required field | PIM |
| TC08 | End-to-End: Add and search for a new employee | PIM |
| TC09 | Verify Admin Add User page | Admin |
| TC10 | Verify OrangeHRM footer and branding link | Footer |
| TC11 | Verify sidebar menu items | Sidebar |

## Framework Architecture

The framework separates test execution, page interactions, browser management, configuration, and test data management into dedicated components.

| Component | Responsibility |
|---|---|
| Page Objects | Manage page locators and UI interactions |
| BasePage | Provide reusable browser interaction methods |
| BaseTest | Manage test setup and teardown |
| DriverManager | Manage WebDriver instances |
| ConfigReader | Read environment configuration |
| DataProviders | Supply external test data to TestNG tests |
| Models | Represent structured test data |
| Test Classes | Implement test scenarios and assertions |
| Resources | Store configuration and JSON test data |
| Allure Report | Present execution results and test steps |

## Test Classes

- `LoginTest.java`
- `EmployeeTest.java`
- `AdminTest.java`
- `FooterTest.java`
- `SidebarTest.java`

## Key Framework Features

### 1. Page Object Model (POM)

Page locators and UI interactions are separated from test classes to reduce code duplication and improve readability, reusability, and maintainability.

Common browser operations are centralized to support consistent interactions across page objects.

### 2. Data-Driven Testing

Test data is maintained externally in JSON format and processed using the Jackson library.

TestNG DataProviders supply the required data to test methods, reducing hardcoded values and separating test logic from test data.

### 3. Parallel Execution

TestNG is configured to execute test groups in parallel through the `testng.xml` configuration file.

The parallel execution configuration uses:

- Parallel mode: `tests`
- Thread count: `3`

This allows multiple test groups to execute concurrently and reduces overall execution time.

### 4. Thread-Safe WebDriver Management

The framework uses `ThreadLocal<WebDriver>` to manage independent browser instances during parallel execution.

Each execution thread maintains its own WebDriver instance to prevent interference between concurrent tests.

### 5. Explicit Waits

Selenium WebDriverWait and ExpectedConditions are used to synchronize test actions with the application's behavior.

Explicit waits improve test stability and avoid unnecessary fixed delays.

### 6. Configuration Management

Environment settings are maintained in the `config.properties` file under `src/test/resources`.

The configuration includes:

- `base.url`: Application base URL
- `browser`: Browser selection
- `explicit.wait`: Explicit wait timeout

Configuration values are read using Java's Properties class, allowing environment settings to be updated without modifying test logic.

### 7. Assertions and Validation

TestNG assertions are used to validate expected application behavior, including:

- Successful navigation and page URLs
- Error and validation messages
- Employee search results
- Employee creation
- Form fields and UI elements
- External branding links
- Sidebar menu items

### 8. Allure Reporting

Allure is integrated with TestNG to provide structured execution reports containing:

- Test execution results
- Test case names and descriptions
- Detailed test steps
- Test execution duration
- Execution status and statistics

## Test Execution Results

The generated Allure Report contains the following execution results:

| Metric | Result |
|---|---:|
| Total Test Cases | 11 |
| Passed | 11 |
| Failed | 0 |
| Skipped | 0 |
| Broken | 0 |
| Pass Rate | 100% |

### Results by Module

| Module | Total | Passed |
|---|---:|---:|
| Login | 3 | 3 |
| Employee Management (PIM) | 5 | 5 |
| Admin | 1 | 1 |
| Footer | 1 | 1 |
| Sidebar | 1 | 1 |
| **Total** | **11** | **11** |

## Prerequisites

Before running the project, ensure the following tools are available:

- Java Development Kit (JDK) 17
- Apache Maven
- Git
- Google Chrome or another supported browser
- Allure Commandline
- IntelliJ IDEA (optional)

## Installation and Setup

1. Clone the repository:

   `git clone https://github.com/shaimaanabih/automation-testing-project.git`

2. Navigate to the project directory:

   `cd automation-testing-project`

3. Open the project using IntelliJ IDEA or another Java IDE.

4. Import the Maven dependencies.

5. Verify the environment settings in `config.properties`.

## Running the Automated Tests

Execute the complete TestNG suite using Maven:

`mvn clean test`

The Maven Surefire Plugin executes the test suite defined in `testng.xml`.

Alternatively, the suite can be executed directly from IntelliJ IDEA using the TestNG configuration file.

## Generating the Allure Report

After completing test execution, generate the static HTML report:

`allure generate allure-results --clean -o allure-report`

To open the generated report locally:

`allure open allure-report`

The generated static HTML report is included in the repository under the `allure-report` directory.

## Version Control and Report Management

The repository includes the automation source code, configuration files, test data, TestNG suite, Maven configuration, and generated Allure HTML report.

Temporary execution results and generated build files are excluded from version control through the `.gitignore` file.

The `allure-results` directory is not committed to the repository.

## Author

**Shaimaa Nabih**

Graduation Project — Software Automation Testing

Developed using Selenium WebDriver, Java, TestNG, and Maven.
