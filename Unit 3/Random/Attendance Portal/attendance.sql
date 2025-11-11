CREATE DATABASE schooldb;
USE schooldb;

CREATE TABLE Attendance (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    StudentID VARCHAR(20),
    Date DATE,
    Status VARCHAR(10)
);