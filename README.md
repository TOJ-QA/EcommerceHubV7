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
