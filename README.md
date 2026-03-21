# Enterprise Banking Test Automation Framework

A professional end-to-end QA automation framework built for testing a simulated online banking platform using **Java, Maven, Selenium WebDriver, JUnit 5, REST Assured, Cucumber, JDBC, Allure, Jenkins, and Docker**.

This project is designed to reflect **real-world enterprise QA practices** used in banking, insurance, and large-scale business applications. It validates critical banking workflows across **UI, API, and database layers**, while also supporting **BDD, reporting, test data management, CI/CD integration, and containerized execution**.

---

## Highlights

- End-to-end automation covering UI, API, and database layers  
- Built using industry-standard tools used in enterprise environments  
- Designed using Page Object Model for maintainability  
- Integrated with CI/CD pipeline using Jenkins  
- Supports containerized execution using Docker  
- Generates professional reports using Allure  
- Demonstrates real-world QA engineering practices  

---

## Project Objective

The purpose of this project is to build a scalable and professional automation framework that demonstrates practical QA engineering skills required in modern companies.

The framework covers:

- UI automation  
- API automation  
- database validation  
- BDD testing  
- data-driven testing  
- reporting  
- CI/CD support  
- Docker-based execution  

---

## Application Under Test

**ParaBank Demo Application**  
https://parabank.parasoft.com/parabank/index.htm

ParaBank is a demo online banking application used to simulate real banking workflows such as:

- user registration  
- secure login  
- account overview  
- new account creation  
- fund transfer  
- bill payment  
- transaction validation  

---

## Technology Stack

- **Language:** Java  
- **Build Tool:** Maven  
- **UI Automation:** Selenium WebDriver  
- **Test Framework:** JUnit 5  
- **API Testing:** REST Assured  
- **BDD:** Cucumber with Gherkin  
- **Database Validation:** JDBC / PostgreSQL  
- **Driver Management:** WebDriverManager  
- **Reporting:** Allure Reports  
- **Mocking:** WireMock  
- **CI/CD:** Jenkins  
- **Containerization:** Docker  

---

## Framework Features

- Professional package structure  
- Page Object Model (POM)  
- reusable driver management  
- centralized base test setup  
- UI automation for key banking workflows  
- REST API validation  
- database verification using SQL  
- JSON-based test data management  
- Allure reporting integration  
- Jenkins pipeline support  
- Docker support  
- parallel execution ready  

---

## Implemented Test Scenarios

### UI Automation
- User login  
- User registration  
- Open new account  
- Transfer funds  
- Bill payment  
- Account overview  

### API Automation
- Account API validation  

### Database Validation
- Database connectivity validation  
- Sample account table verification  

### BDD
- Login feature using Gherkin and Cucumber  

---

## Project Structure

```text
enterprise-banking-test-automation-framework
│
├── Jenkinsfile
├── Dockerfile
├── pom.xml
├── README.md
├── .gitignore
│
└── src
    ├── main
    │   ├── java
    │   └── resources
    │
    └── test
        ├── java
        │   └── com.banking.framework
        │       ├── api
        │       ├── base
        │       ├── config
        │       ├── constants
        │       ├── database
        │       ├── drivers
        │       ├── listeners
        │       ├── pages
        │       ├── testdata
        │       ├── tests
        │       └── utils
        │
        └── resources
            ├── config
            ├── features
            ├── sql
            └── testdata
Key Components
drivers

Contains the central DriverManager used to initialize and quit the browser.

base

Contains BaseTest, which provides common setup and teardown for test classes.

pages

Contains Page Object Model classes for ParaBank pages.

tests

Contains UI and BDD test classes.

api

Contains REST Assured-based API tests.

database

Contains JDBC-based database validation classes.

utils

Contains reusable utility classes such as test data readers.

resources/testdata

Contains external test data files such as JSON.

resources/features

Contains Cucumber feature files.

How to Run the Project
1. Clone the repository
git clone https://github.com/Srikanth515341/enterprise-banking-test-automation-framework.git
cd enterprise-banking-test-automation-framework
2. Run all tests
mvn clean test
3. Generate Allure report
allure serve target/allure-results
Jenkins Execution

A Jenkins pipeline file is included in the project root.

The pipeline performs:

source checkout
Maven clean
test execution
Allure report generation
artifact archiving

File:

Jenkinsfile
Docker Execution

A Dockerfile is included in the project root for containerized test execution.

Build image:

docker build -t banking-framework .

Run container:

docker run --rm banking-framework
Reporting

The framework uses Allure Reports for professional test reporting.

Allure provides:

test execution summary
pass/fail statistics
suite breakdown
execution timing
readable test insights
Real-World QA Practices Demonstrated

This project demonstrates practical QA engineering capabilities such as:

automation framework design
test layer separation
maintainable page objects
reusable base classes
externalized test data
API validation
database validation
BDD approach
reporting and CI/CD readiness
Current Status

The framework currently includes:

working Maven automation project
passing UI automation tests
API and DB validation layers
Allure reporting
Jenkins pipeline
Docker support
Future Enhancements

Possible future improvements:

advanced assertions and validations
screenshots on failure
Excel/CSV data providers
environment-specific configuration files
richer API assertions
contract testing improvements
stronger mocking coverage
GitHub Actions integration

This project was built as a professional QA automation portfolio project to demonstrate practical real-world automation engineering skills for full-time QA / SDET opportunities.

Author
Srikanth Nelluri
Master's in Software Engineering EPITA – Paris
Quality Assurance Engineer Intern at Quandela