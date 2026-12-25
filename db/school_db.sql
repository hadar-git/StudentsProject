CREATE DATABASE school_db;
USE school_db;

CREATE TABLE course (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100),
    day VARCHAR(10),
    start_time TIME,
    end_time TIME,
    sum_hours INT,
    price DOUBLE
);

CREATE TABLE student (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100),
    address VARCHAR(200),
    username VARCHAR(50),
    password VARCHAR(50),
    birth_date DATE
);
