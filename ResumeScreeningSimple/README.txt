RESUME SCREENING SYSTEM - SIMPLE JAVA + JDBC + MYSQL

REQUIREMENTS
1. JDK 11 or later
2. MySQL Server (XAMPP MySQL is also okay)
3. MySQL Connector/J (JDBC driver)

DATABASE SETUP
1. Start MySQL.
2. Open phpMyAdmin or MySQL Workbench.
3. Run database.sql.
4. Open DBConnection.java and enter your MySQL root password.
   If root has no password, keep PASSWORD = "".

ADD JDBC DRIVER
Add the MySQL Connector/J JAR to your project's Libraries / classpath.
For IntelliJ: File > Project Structure > Modules > Dependencies > + > JARs.
For NetBeans: right-click project > Properties > Libraries > Add JAR/Folder.

RUN
Run src/resumescreening/Main.java.

TEST RESUME PATHS
Use the full path to one of the sample files:
.../ResumeScreeningSimple/resumes/resume1.txt
.../ResumeScreeningSimple/resumes/resume2.txt
.../ResumeScreeningSimple/resumes/resume3.txt

Example required skills:
Java, MySQL, JDBC, HTML

HOW THE MATCH SCORE WORKS
The program reads the resume text file. It checks each required job skill.
Score = (number of matched skills / number of required skills) * 100.
Example: 3 matched skills out of 4 = 75%.

IMPORTANT
This is a simple keyword-based resume screening project, not an AI/ML model.
The candidate's typed Skills field is saved for display. The matching score is
calculated from the contents of the resume text file.
