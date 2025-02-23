CREATE TABLE IF NOT EXISTS user_data (
    id int AUTO_INCREMENT PRIMARY KEY,
    name varchar(100),
    mobile_number varchar(100),
    city varchar(100),
    skill_id int
);

CREATE TABLE IF NOT EXISTS skill (
    id int AUTO_INCREMENT PRIMARY KEY,
    name varchar(100)
);