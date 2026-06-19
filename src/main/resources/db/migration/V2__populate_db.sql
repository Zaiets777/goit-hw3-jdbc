INSERT INTO worker (name, birthday, level, salary) VALUES
('Ivan', '1990-01-01', 'Senior', 5000),
('Petro', '1995-05-15', 'Middle', 3000),
('Anna', '2000-10-20', 'Junior', 1000);

INSERT INTO client (name) VALUES ('Google'), ('Apple');

INSERT INTO project (client_id, start_date, finish_date) VALUES
(1, '2023-01-01', '2023-12-31'),
(2, '2023-02-01', '2024-05-01');

INSERT INTO project_worker (project_id, worker_id) VALUES
(1, 1), (1, 2), (2, 1), (2, 3);