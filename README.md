🛒 EcommerceHub V7
Hybrid Test Automation Framework | Selenium • Java • TestNG • Maven
A modular UI test automation framework for an e-commerce application, designed for maintainability, repeatable execution, and extensible reporting.





Repository · Getting Started · Execution · Architecture
</div>📖 Overview
EcommerceHub V7 is a Java-based Selenium automation project organized around a hybrid testing approach: reusable page objects, TestNG test orchestration, Maven dependency management, and supporting utilities for test data, logging, and reports.

It is intended as a practical foundation for automated e-commerce regression and smoke testing, and as a demonstration of QA automation engineering practices.
Implementation note: The public repository confirms the dependencies and top-level folders described below. Some advanced features in this document are marked verify/configure because their Java implementations were not fully inspected. Adjust those descriptions to match the actual source before publishing.

✨ Key Capabilities
Area	Approach / Tool
Browser automation	Selenium WebDriver 4.51.0
Programming language	Java
Test management	TestNG 7.12.0
Build and dependencies	Apache Maven
UI design pattern	Page Object Model (verify implementation)
Data-driven testing	Apache POI 6.0.0 and TestNG DataProvider (verify wiring)
Execution reporting	ExtentReports 5.1.2; TestNG output
Logging	Apache Log4j2 2.26.1
Failure diagnostics	Screenshots and listeners (verify implementation)
CI/CD	Maven CLI; Jenkins integration can be configured
Email utilities	Apache Commons Email 1.6.0 dependency


🏗️ Framework Architecture
                         ┌───────────────────────┐
                         │    TestNG Suite       │
                         │     testng.xml        │
                         └───────────┬───────────┘
                                     │
                         ┌───────────▼───────────┐
                         │      Test Cases       │
                         └───────────┬───────────┘
                                     │
                ┌────────────────────▼────────────────────┐
                │    Page Objects / Reusable Actions      │
                └────────────────────┬────────────────────┘
                                     │
                         ┌───────────▼───────────┐
                         │  Selenium WebDriver   │
                         └───────────┬───────────┘
                                     │
                         ┌───────────▼───────────┐
                         │  E-commerce Web App   │
                         └───────────────────────┘

        Supporting services: Test Data • Logs • Reports • Screenshots
The architecture separates test intent from page interaction logic, helping reduce duplication and simplify maintenance as the test suite grows.
📂 Repository Structure
The following top-level paths are visible in the public repository:
EcommerceHubV7/
├── src/
│   └── test/               # Automation test source tree
├── testData/               # Test data assets
├── screenshots/            # Screenshot artifacts
├── reports/                # Reporting artifacts
├── logs/                   # Execution logs
├── test-output/            # TestNG-generated output
├── target/                 # Maven build artifacts
├── pom.xml                 # Maven dependencies and build configuration
├── testng.xml              # TestNG suite configuration
└── README.md               # Project documentation
The detailed package layout inside src/test should be checked against the actual repository before adding a package-by-package tree (for example, pageObjects, testCases, testBase, and utilities).

🧰 Technology Stack
Component	Version in pom.xml	Purpose
Selenium Java	4.51.0	Browser interaction and UI automation
TestNG	7.12.0	Test execution, assertions, groups, and suites
ExtentReports	5.1.2	HTML execution reporting
Apache POI / POI OOXML	6.0.0	Excel file support
Log4j API / Core	2.26.1	Application and test logging
Log4j SLF4J binding	2.26.1	Logging bridge
Apache Commons Email	1.6.0	Email functionality
Maven Surefire	3.5.4	Maven test execution plugin
Maven Compiler Plugin	3.16.0	Java compilation plugin


🚀 Getting Started
Prerequisites
- JDK installed and JAVA_HOME configured (Java 21 is a practical starting point; verify project compiler settings).
- Apache Maven installed, or use an IDE with Maven integration.
- Google Chrome, Mozilla Firefox, or another browser supported by the project's WebDriver setup.
- Git installed.
- Network access for first-time Maven dependency downloads.
Clone the repository
git clone https://github.com/sasiddiq/EcommerceHubV7.git
cd EcommerceHubV7
Confirm your environment
java -version
mvn -version
Download dependencies and compile tests
mvn clean test-compile
If the test source or environment requires additional properties, configure them before running the full suite.
▶️ Running Tests
The repository contains a root-level testng.xml and configures Maven Surefire to use it.
Run the configured suite
mvn clean test
Run from an IDE
1. Import the project as an Existing Maven Project.
2. Allow Maven dependencies to resolve.
3. Open testng.xml.
4. Run the suite with the TestNG plugin/integration.
5. Inspect the output under the configured reporting directories.
Targeted TestNG execution
TestNG supports group-based and class-based execution. Exact commands depend on the suite definitions and Surefire configuration. For example, after confirming group definitions:
mvn test -Dgroups=regression
Validate targeted commands against the project's testng.xml and any custom listeners or configuration before documenting them as supported workflows.

🧪 Test Design
A well-structured hybrid framework typically separates responsibilities:
- Test classes express scenarios and assertions.
- Page objects encapsulate locators and UI interactions.
- Base/setup code handles browser creation and cleanup.
- Utilities manage test data, screenshots, and configuration.
- Listeners respond to test lifecycle events for logging and reporting.
Illustrative TestNG test
The example below demonstrates the intended separation of concerns; it is not copied from this repository.
@Test(groups = {"smoke", "regression"})
public void userCanOpenLoginPage() {
    HomePage home = new HomePage(getDriver());
    home.clickMyAccount();
    home.goToLogin();
    // Assert the expected login page state here.
}
📊 Data-Driven Testing
The project declares Apache POI dependencies for Excel handling. When paired with TestNG @DataProvider, Excel-backed data can support reusable scenarios with multiple input combinations.

Recommended flow: Excel workbook → data reader utility → TestNG DataProvider → test method → result/report.

Verify the actual workbook paths, sheet names, and DataProvider classes in src/test before adding concrete execution examples.
📈 Reporting, Logging & Screenshots
The repository includes directories named reports/, logs/, screenshots/, and test-output/, as well as ExtentReports and Log4j2 dependencies.
Artifact	Typical purpose
reports/	Custom HTML or summary reports
test-output/	TestNG-generated reports
logs/	Runtime and diagnostic log files
screenshots/	Visual evidence captured during test execution


Recommended reporting behavior (verify implementation): log test start/end, record assertion failures, capture screenshots on failure, attach evidence to ExtentReports, and retain useful build artifacts in CI.
🔁 Continuous Integration with Jenkins
The framework can be executed from a Jenkins job that checks out the repository and invokes Maven. A basic pipeline template is provided below; this is a suggested integration, not a verified committed Jenkinsfile.
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Run TestNG Suite') {
            steps { bat 'mvn -B clean test' }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'reports/**/*,screenshots/**/*,logs/**/*,test-output/**/*',
                             allowEmptyArchive: true
        }
    }
}
Jenkins setup notes: This example assumes a Windows agent, Jenkins installations named JDK21 and Maven3, Git checkout configuration, and a browser/WebDriver environment. On Linux agents, replace bat with sh. Configure a test-report publisher separately if needed.
🛠️ Troubleshooting
Issue	What to check
Git clone fails	Repository URL, Git installation, network/proxy, and credentials if required
Maven dependencies fail	Maven settings, repository access, Java version, and pom.xml
NoSuchElementException	Locator validity, waits, frames/windows, page state, and browser differences
Tests not discovered	testng.xml, package/class naming, TestNG annotations, Surefire configuration
Browser does not start	Browser availability, driver setup, permissions, and headless configuration
Reports missing	Reporter/listener registration, output paths, filesystem permissions


🔐 Configuration & Repository Hygiene
- Keep passwords, tokens, and credentials out of committed source and configuration files.
- Prefer environment variables or CI credentials stores for secrets.
- Avoid committing generated build artifacts and temporary test outputs unless intentionally publishing examples.
- Consider adding or updating .gitignore for target/, transient test-output/, logs, and temporary screenshots/reports.
- Do not expose personal or production customer data in Excel fixtures, logs, screenshots, or reports.
🗺️ Potential Enhancements
- [ ] Document verified test modules and real end-to-end scenarios.
- [ ] Add a concise package-level architecture diagram.
- [ ] Add CI execution with published reports and archived screenshots.
- [ ] Introduce browser/environment configuration through CI parameters.
- [ ] Document retry logic, parallel execution, and thread safety if implemented.
- [ ] Add sample sanitized ExtentReports screenshots.
- [ ] Add a CONTRIBUTING guide and an appropriate LICENSE file.
👨‍💻 Maintainer
Shadab Siddiqui
GitHub: @sasiddiq
<div align="center">Built to demonstrate practical, maintainable QA automation engineering.

⭐ If you find this project useful, consider starring the repository.
# 🛒 EcommerceHubV7
## 🚀 Hybrid Automation Framework | Quality Assurance & Test Automation

<p align="center">

![QA Automation](https://img.shields.io/badge/QA-Automation-blue?style=for-the-badge&logo=selenium&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-Framework-red?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-purple?style=for-the-badge&logo=apachemaven&logoColor=white)

![Git](https://img.shields.io/badge/Git-Version_Control-orange?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-Repository-black?style=for-the-badge&logo=github&logoColor=white)
![Jenkins](https://img.shields.io/badge/Jenkins-CI%2FCD-blue?style=for-the-badge&logo=jenkins&logoColor=white)
![ExtentReports](https://img.shields.io/badge/ExtentReports-Reporting-purple?style=for-the-badge)

</p>

---

## 🌟 Project Overview

**EcommerceHubV7** is a Java-based Hybrid Automation Framework developed to automate functional testing of an e-commerce web application.

The framework combines industry-standard QA automation tools and practices to support reusable test components, data-driven testing, cross-browser execution, parallel testing, automated reporting, and test execution management.

This project demonstrates hands-on experience developing and expanding a hybrid automation framework while exploring how individual QA tools work together throughout the software testing lifecycle.

### 🎯 Project Objectives

- Develop a structured and reusable automation framework.
- Automate critical e-commerce user workflows.
- Implement Page Object Model (POM).
- Support data-driven testing using Excel.
- Execute tests across multiple browsers.
- Generate detailed HTML test reports.
- Capture execution logs and test screenshots.
- Explore Continuous Integration and Jenkins integration.
- Improve test maintainability, scalability, and reliability.

---

## 🧰 Technology Stack

| Technology | Purpose |
|:---|:---|
| ☕ Java 21 | Programming language |
| 🌐 Selenium WebDriver 4.51.0 | Browser automation |
| 🧪 TestNG 7.12.0 | Test execution and management |
| 📦 Apache Maven | Dependency and build management |
| 📊 Apache POI 6.0.0 | Excel test data handling |
| 📈 ExtentReports 5.1.2 | HTML test reporting |
| 📝 Log4j 2.26.1 | Logging and debugging |
| 🔀 Git | Version control |
| 🐙 GitHub | Source code management |
| ⚙️ Jenkins | Continuous Integration exploration |

---

## 🏗️ Framework Architecture

The Hybrid Automation Framework combines reusable components and structured test execution.

### 🔷 Framework Architecture Diagram

<img width="1536" height="1024" alt="🏗️ Hybrid Automation Framework Architecture" src="https://github.com/user-attachments/assets/676de061-bf82-4549-8ef5-ce8166d7a8fe" />
```

### 🧩 Framework Components

| Component | Responsibility |
|:---|:---|
| Page Objects | Manage application page elements and interactions |
| BasePage | Provide reusable page object initialization |
| BaseClass | Manage browser setup and reusable methods |
| Test Cases | Execute application test scenarios |
| Utilities | Provide reusable framework functionality |
| Test Data | Store external test data |
| Configuration | Maintain common application settings |
| Reports | Display test execution results |
| Logs | Record execution details and errors |

---

## 🧪 Testing Capabilities

The framework covers multiple automation approaches:

![Functional Testing](https://img.shields.io/badge/Functional-Testing-2563EB?style=flat-square)
![Data Driven](https://img.shields.io/badge/Data--Driven-Testing-16A34A?style=flat-square)
![Regression](https://img.shields.io/badge/Regression-Testing-9333EA?style=flat-square)

- ✅ Functional Testing
- ✅ Data-Driven Testing
- ✅ Smoke Testing
- ✅ Regression Testing
- ✅ Cross-Browser Testing
- ✅ Parallel Execution
- ✅ Screenshot Capture
- ✅ Retry Mechanism

### 🌐 Cross-Browser Testing

The TestNG suite is configured to execute test scenarios across three browsers:

| Browser | Execution |
|:---|:---|
| Google Chrome | Supported in TestNG suite |
| Mozilla Firefox | Supported in TestNG suite |
| Microsoft Edge | Supported in TestNG suite |

The TestNG XML configuration includes browser parameters and parallel test execution.

### 🛍️ Automated E-Commerce Test Scenarios

The project includes automated test classes covering important e-commerce workflows.

| Test Case | Scenario |
|:---|:---|
| TC01 | Launch Application |
| TC02 | User Login |
| TC02_Login2_DataDriven | Data-Driven Login |
| TC03 | Add Product to Cart |
| TC04 | Complete Purchase |
| TC05 | Add Product to Wishlist |
| TC06 | Add Affiliate |

---

## 📊 Reporting & Logging

Test execution results are supported by reporting and logging components.

### 📈 ExtentReports

ExtentReports provides HTML test reports to help review execution results, test status, and failures.

### 📝 Log4j

Log4j supports execution logging and debugging by recording relevant framework activity.

### 📸 Screenshots

The project includes a screenshots directory for storing test execution screenshots.

### 📁 Reporting Components

| Tool | Function |
|:---|:---|
| ExtentReports | HTML test reporting |
| Log4j | Execution logging |
| Apache POI | Excel test data management |
| TestNG | Test execution results |
| Screenshots | Visual evidence of test execution |

---

## ⚙️ Jenkins CI/CD Workflow

Jenkins is being explored as part of the framework's Continuous Integration and Continuous Delivery (CI/CD) development.

The intended workflow demonstrates how source code changes can trigger automated builds, test execution, reporting, and feedback.

### 🚀 Jenkins Automation Pipeline

![Jenkins CI/CD Workflow](images/jenkins-workflow.png)

### 🔄 Pipeline Stages

| Stage | Description |
|:---|:---|
| 1. GitHub Commit | Source code is pushed to GitHub |
| 2. Jenkins Trigger | Jenkins initiates the build process |
| 3. Maven Build | Maven compiles the project and resolves dependencies |
| 4. TestNG Execution | Automated test cases are executed |
| 5. ExtentReports | Test execution reports are generated |
| 6. Build Result | Pass/fail status and feedback are reviewed |

**CI/CD Objectives:**

- Automate build and test execution.
- Improve testing consistency.
- Support continuous integration.
- Generate automated test reports.
- Monitor build and test results.
- Explore automated feedback and notifications.

*Note: The diagram illustrates the intended Jenkins workflow. Pipeline configuration and integration are ongoing learning and development activities.*

---

## 📂 Project Structure

```text
EcommerceHubV7/
│
├── .settings/
│
├── src/
│   └── test/
│       └── java/
│           ├── pageObjects/
│           ├── testCases/
│           ├── utilities/
│           └── ...
│
├── logs/
│
├── reports/
│
├── screenshots/
│
├── testData/
│
├── test-output/
│
├── target/
│
├── .classpath
├── .gitignore
├── .project
│
├── pom.xml
├── testng.xml
│
├── Testing.txt
└── Testing2.txt
```

*The directory structure represents the project's main repository organization. Individual packages and files may evolve as the framework develops.*

---

## ▶️ Getting Started

### Prerequisites

Before running the framework, ensure the following are installed:

- Java Development Kit (JDK 21)
- Eclipse IDE or another Java IDE
- Apache Maven
- Google Chrome, Mozilla Firefox, or Microsoft Edge
- Git
- TestNG support in your IDE

### 1. Clone the Repository

```bash
git clone https://github.com/TOJ-QA/EcommerceHubV7.git
```

### 2. Navigate to the Project

```bash
cd EcommerceHubV7
```

### 3. Import the Project

Import the project into Eclipse as an existing Maven project.

Allow Maven to resolve the dependencies defined in `pom.xml`.

### 4. Execute Tests

Run the Maven test command:

```bash
mvn clean test
```

Alternatively, execute the `testng.xml` suite through Eclipse.

### 5. Review Test Results

Review the generated test results in the project reporting and output directories.

---

## 📦 Maven Build Goals

The framework uses Maven for dependency management and build execution.

Common Maven commands:

| Command | Purpose |
|:---|:---|
| `mvn clean` | Remove previous build output |
| `mvn compile` | Compile source code |
| `mvn test` | Execute tests |
| `mvn clean test` | Clean and execute tests |
| `mvn dependency:tree` | Review project dependencies |

---

## 🎓 Skills Demonstrated

![Java](https://img.shields.io/badge/Java-Programming-orange?style=flat-square)
![QA](https://img.shields.io/badge/QA-Engineering-blue?style=flat-square)
![Selenium](https://img.shields.io/badge/Automation-Selenium-green?style=flat-square)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-Build-purple?style=flat-square)
![Jenkins](https://img.shields.io/badge/Jenkins-CI%2FCD-orange?style=flat-square)

- Quality Assurance and Software Testing
- Java Programming
- Selenium WebDriver Automation
- TestNG Framework
- Page Object Model
- Data-Driven Testing
- Cross-Browser Testing
- Parallel Test Execution
- Maven Build Management
- Test Reporting and Logging
- Apache POI and Excel Integration
- Git and GitHub
- Jenkins and CI Fundamentals
- Automation Framework Development

---

## 🔮 Future Enhancements

The framework will continue evolving with additional automation capabilities.

Planned areas of improvement include:

- Expand automated test coverage.
- Enhance framework reusability.
- Improve reporting and failure analysis.
- Expand cross-browser testing.
- Strengthen Jenkins integration.
- Continue developing CI/CD workflows.
- Improve test execution and maintenance.

---

## 📁 Repository

<p align="center">

[![GitHub Repository](https://img.shields.io/badge/VIEW%20PROJECT-GitHub-181717?style=for-the-badge&logo=github)](https://github.com/TOJ-QA/EcommerceHubV7)

</p>

**Repository:** [TOJ-QA / EcommerceHubV7](https://github.com/TOJ-QA/EcommerceHubV7)

---

## 👩‍💻 About This Project

EcommerceHubV7 represents hands-on development and continued learning in Quality Assurance and Test Automation.

The project focuses on applying automation concepts, building reusable testing components, and understanding how individual tools work together within a hybrid automation framework.

It reflects an ongoing commitment to strengthening technical skills, improving problem-solving abilities, and developing practical experience with industry-standard QA tools.

---

<p align="center">

### 💡 Learn. Build. Test. Improve. Repeat.

**🚀 QUALITY IS NOT AN ACCIDENT. IT IS THE RESULT OF TESTING.**

*EcommerceHubV7 | Hybrid Automation Framework | TOJ-QA*

</p>
>>>>>>> f00e9e0ad724510f9cda9ad6cd8b158487f560b8
