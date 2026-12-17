\# SmartClassroom – Smart Classroom Management System



A web-based classroom management system designed to simplify academic activities and improve communication between teachers, students, and parents.



\## Features



\- \*\*Dashboard:\*\* Overview of classroom activities.

\- \*\*Student Management:\*\* Add, view, update, and manage student details.

\- \*\*Attendance Management:\*\* Record and monitor student attendance.

\- \*\*Assignment Management:\*\* Create and manage assignments.

\- \*\*Marks Management:\*\* Store and manage student marks.

\- \*\*Announcements:\*\* Share important classroom announcements.

\- \*\*Email Notifications:\*\* Send email updates to parents regarding attendance, marks, and announcements.



\## Technologies Used



\*\*Frontend\*\*

\- HTML

\- CSS

\- JavaScript



\*\*Backend\*\*

\- Java

\- Spring Boot

\- Spring Data JPA

\- Hibernate



\*\*Database\*\*

\- MySQL



\*\*Email Service\*\*

\- SMTP (Brevo)



\*\*Tools\*\*

\- Visual Studio Code

\- IntelliJ IDEA

\- Maven

\- Git and GitHub



\## Project Structure



```text

SmartClassroom/

├── backend/

│   ├── src/

│   │   ├── main/

│   │   │   ├── java/

│   │   │   └── resources/

│   │   └── test/

│   └── pom.xml

│

├── frontend/

│   ├── images/

│   ├── index.html

│   ├── dashboard.html

│   ├── students.html

│   ├── attendance.html

│   ├── assignments.html

│   ├── marks.html

│   ├── announcements.html

│   ├── script.js

│   └── style.css

│

└── README.md

```



\## Getting Started



\### Prerequisites



\- Java JDK

\- Maven

\- MySQL

\- A modern web browser



\### Backend Setup



1\. Clone the repository:



```bash

git clone https://github.com/honixaaffrin/SmartClassroom.git

```



2\. Open the backend folder.



3\. Create your own `application.properties` file inside:



```text

backend/src/main/resources/

```



4\. Configure your own MySQL database connection and SMTP credentials.



5\. Run the Spring Boot application:



```bash

mvn spring-boot:run

```



\### Frontend Setup



1\. Open the `frontend` folder.

2\. Open `index.html` in your browser.

3\. Ensure the backend server and database are running.



\## Security Note



Sensitive configuration files and credentials are excluded from this repository. Configure your own database and email credentials before running the application.



\## Developer



\*\*Honixa Affrin G.A.\*\*



B.E. Computer Science and Engineering  

University College of Engineering, BIT Campus  

Anna University, Trichy



GitHub: \[honixaaffrin](https://github.com/honixaaffrin)



\---



\*Developed as an academic project to simplify classroom management through web technology.\*

