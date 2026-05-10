CREATE DATABASE IF NOT EXISTS inmobiliaria_db;

CREATE USER IF NOT EXISTS 'inmob_user'@'localhost' 
    IDENTIFIED BY 'inmob1234';
    
GRANT ALL PRIVILEGES ON inmobiliaria_db.* 
    TO 'inmob_user'@'localhost';
    
FLUSH PRIVILEGES;