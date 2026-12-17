CREATE TABLE departments (
    department_id SERIAL PRIMARY KEY,
    name CHAR(30) NOT NULL,
    phone CHAR(15) NULL
);

CREATE TABLE employees (
    employee_id SERIAL PRIMARY KEY,
    last_name VARCHAR(20) NOT NULL,
    first_name VARCHAR(10) NOT NULL,
    position VARCHAR(20) NULL,
    department_id INT NOT NULL,
    CONSTRAINT fk_departments_employees
        FOREIGN KEY (department_id) REFERENCES departments(department_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE tasks (
    task_id SERIAL PRIMARY KEY,
    description VARCHAR(50) NOT NULL,
    employee_id INT NOT NULL,
    CONSTRAINT fk_employees_tasks
        FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- Наповнення тестовими даними
INSERT INTO departments (name, phone) VALUES
('Відділ розробки', '+380441112233'),
('Відділ тестування', '+380444445566'),
('HR-відділ', NULL);

INSERT INTO employees (last_name, first_name, position, department_id) VALUES
('Коваленко', 'Олександр', 'Senior Developer', 1),
('Шевченко', 'Марія', 'Backend Developer', 1),
('Бондаренко', 'Ігор', 'QA Engineer', 2),
('Ткаченко', 'Олена', NULL, 3);

INSERT INTO tasks (description, employee_id) VALUES
('Розробити API авторизації', 1),
('Оптимізувати SQL-запити', 1),
('Налаштувати Docker-контейнери', 2),
('Написати інтеграційні тести', 3),
('Провести співбесіди кандидатів', 4);
