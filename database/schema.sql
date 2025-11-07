
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS admin (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO admin (username, password) VALUES ('admin', 'admin123');

INSERT INTO students (name, email, course, address) VALUES
('John Doe', 'john.doe@example.com', 'Computer Science', '123 Main Street, City, State 12345'),
('Jane Smith', 'jane.smith@example.com', 'Electrical Engineering', '456 Oak Avenue, City, State 67890'),
('Bob Johnson', 'bob.johnson@example.com', 'Mechanical Engineering', '789 Pine Road, City, State 11111');

SELECT * FROM admin;
SELECT * FROM students;

