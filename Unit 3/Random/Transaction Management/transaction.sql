CREATE DATABASE bankdb;
USE bankdb;

CREATE TABLE Account (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    balance DOUBLE
);

INSERT INTO Account VALUES (1, 'Alice', 1000), (2, 'Bob', 800);