
CREATE DATABASE IF NOT EXISTS test;


CREATE TABLE deployment (
                            id BIGINT NOT NULL AUTO_INCREMENT,
                            name VARCHAR(255) NULL,
                            namespace VARCHAR(255) NULL,
                            status VARCHAR(255) NULL,
                            PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


INSERT INTO deployment_entity (name, namespace, status)
VALUES ('nginx', 'default', 'RUNNING');