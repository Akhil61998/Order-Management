CREATE DATABASE order_db;
USE order_db;


CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_email VARCHAR(100),
    product VARCHAR(100),
    amount DECIMAL(10,2),
    status VARCHAR(50)
);

select * from orders;