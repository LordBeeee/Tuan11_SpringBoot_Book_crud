CREATE DATABASE qlthuvien;
USE qlthuvien;

CREATE TABLE books (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       title VARCHAR(255) NOT NULL,
                       author VARCHAR(150) NOT NULL,
                       category VARCHAR(100),
                       publisher VARCHAR(150),
                       published_year INT,
                       quantity INT DEFAULT 0,
                       description TEXT,
                       image_url VARCHAR(255),
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);