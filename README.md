**Integration of Cucumber 7 with Selenium and JUnit 5**

This project is a minimal demonstration of how to set up and execute automated UI tests using Cucumber 7, Selenium WebDriver, and JUnit 5 on a modern Java stack.
It provides a clean and maintainable structure suitable for BDD-style test automation.
1. 🚀 Technologies Used<br>
````
Cucumber 7.6.0

Java 17

JUnit Jupiter 5.9.0

Maven 3.x

Selenium WebDriver 4.35.0
````
These versions are aligned with the configuration defined in the project’s pom.xml.

**2. 📂 Project Overview**

This framework demonstrates:

* Behavior‑Driven Development (BDD) using Cucumber

* Test execution powered by JUnit 5 Platform

* Browser automation with Selenium WebDriver

* Automatic driver management through Selenium Manager


**3. ▶️ Running the Tests**
````
mvn clean verify
````
This command will:

* Clean the project

* Compile the code

* Execute all Cucumber scenarios

* Generate test reports under target/