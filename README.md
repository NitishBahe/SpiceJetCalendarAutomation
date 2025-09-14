# ✈️ SpiceJet Automation Assignment  

This repository contains the automation framework developed to test **SpiceJet’s web application**.  
The goal of this assignment is to demonstrate **test automation skills** using modern frameworks and best practices.  

---

## 🚀 Features  
- Automated test cases for critical SpiceJet booking workflows.  
- Scalable and maintainable framework with **Page Object Model (POM)**.  
- **TestNG** for test execution with detailed reporting.  
- Supports **cross-browser testing**.  
- Integrated with **Maven** for build and dependency management.  

---

## 📽️ Demo  
(Add screenshots, GIFs, or video links showing the test execution/demo here 👇)  

![Test Execution Demo](demo.gif)  

---

## 📂 Project Structure  

SpiceJet-Automation/
│── src/
│   ├── main/
│   │   └── java/
│   │       └── com.spicejet.automation/     # Framework utilities & helpers
│   ├── test/
│   │   └── java/
│   │       └── com.spicejet.tests/          # Test classes
│── testng.xml                               # TestNG suite configuration
│── pom.xml                                  # Maven dependencies
│── reports/                                 # Test execution reports
│── README.md                                # Project documentation


---

## ⚙️ Tech Stack  
- **Language**: Java ☕  
- **Build Tool**: Maven 🛠️  
- **Test Framework**: TestNG ✅  
- **Automation Library**: Selenium WebDriver 🌐  
- **Reporting**: ExtentReports / Allure 📊  
- **CI/CD (optional)**: Jenkins ⚡  

---

## 🛠️ How to Run  

### Prerequisites  
- Install **Java 11+**  
- Install **Maven 3.6+**  
- Install any IDE (IntelliJ IDEA / Eclipse)  
- Install Chrome/Firefox browsers  

### Steps  
1. Clone the repository  
   ```bash
   git clone https://github.com/your-username/spicejet-automation.git
   cd spicejet-automation


2. Run tests using Maven
   ```bash
   mvn clean test


3. To run with TestNG suite
   ```bash
   mvn clean test -DsuiteXmlFile=testng.xml

View reports

Navigate to the reports/ folder.

Open the latest report (.html) in a browser.

📌 Test Scenarios Covered

Search for flights (One-way & Round-trip).

Validate error messages for invalid inputs.

Verify passenger details page.

End-to-end booking flow (if available).

🤝 Contribution

Contributions are welcome! Feel free to fork this repo, create a branch, and raise a PR.

📄 License

This project is for assignment/demo purposes only and not affiliated with SpiceJet.
