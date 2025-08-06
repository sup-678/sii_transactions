CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    timestamp TIMESTAMP NOT NULL,
    type VARCHAR(100),
    actor VARCHAR(100),
    data JSON
);
