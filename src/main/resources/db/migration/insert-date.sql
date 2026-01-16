INSERT INTO department (name) VALUES
    ('HR'),
    ('Sales'),
    ('IT'),
    ('Support'),
    ('Manager');

INSERT INTO employee (name, surname, position, salary, department_id) VALUES
    ('Anna', 'Ivanova', 'HR-Manager', 120000.00, 1),
    ('Petr', 'Sidorov', 'Recruter', 75000.00, 1),
    ('Maria', 'Kozlova', 'Recruter', 150000.00, 1),

    ('Alexey', 'Petrov', 'Marketolog', 85000.00, 2),
    ('Elena', 'Smirnova', 'SMM-Manager', 70000.00, 2),

    ('Dmitry', 'Voronov', 'Backend-developer', 90000.00, 3),
    ('Olga', 'Nikitina', 'Fullstack-developer', 110000.00, 3),

    ('Ivan', 'Fedorov', 'Operator', 80000.00, 4),
    ('Tatiana', 'Morozova', 'Helper', 82000.00, 4),

    ('Sergey', 'Lebedev', 'Manager', 60000.00, 5),
    ('Natalia', 'Vasilieva', 'Manager', 65000.00, 5);