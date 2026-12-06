
-- Creacion de la base de datos
CREATE DATABASE IF NOT EXISTS bd_formas;

-- Activacion de la base de datos
USE bd_formas;

-- Creacion de las tablas

CREATE TABLE IF NOT EXISTS t_circulos(
                                         id INT PRIMARY KEY AUTO_INCREMENT,
                                         radio DOUBLE
);

CREATE TABLE IF NOT EXISTS t_rectangulos(
                                            id INT PRIMARY KEY AUTO_INCREMENT,
                                            largo DOUBLE,
                                            ancho DOUBLE
);

CREATE TABLE IF NOT EXISTS t_cuadrados(
                                          id INT PRIMARY KEY AUTO_INCREMENT,
                                          lado DOUBLE
);

CREATE TABLE IF NOT EXISTS t_rombos(
                                       id INT PRIMARY KEY AUTO_INCREMENT,
                                       diagonal_mayor DOUBLE,
                                       diagonal_menor DOUBLE
);

CREATE TABLE IF NOT EXISTS t_equilateros(
                                            id INT PRIMARY KEY AUTO_INCREMENT,
                                            lado DOUBLE
);

CREATE TABLE IF NOT EXISTS t_isosceles(
                                          id INT PRIMARY KEY AUTO_INCREMENT,
                                          lado_igual DOUBLE,
                                          lado_diferente DOUBLE
);

CREATE TABLE IF NOT EXISTS t_escalenos(
                                          id INT PRIMARY KEY AUTO_INCREMENT,
                                          lado1 DOUBLE,
                                          lado2 DOUBLE,
                                          lado3 DOUBLE
);

CREATE TABLE IF NOT EXISTS t_cilindros(
                                          id INT PRIMARY KEY AUTO_INCREMENT,
                                          id_tapa INT NOT NULL,
                                          id_costado INT NOT NULL,
                                          FOREIGN KEY (id_tapa) REFERENCES t_circulos(id),
    FOREIGN KEY (id_costado) REFERENCES t_rectangulos(id)
    );

CREATE TABLE IF NOT EXISTS t_cubos(
                                      id INT PRIMARY KEY AUTO_INCREMENT,
                                      id_cara INT NOT NULL,
                                      FOREIGN KEY (id_cara) REFERENCES t_cuadrados(id)
    );

CREATE TABLE IF NOT EXISTS t_tetraedros(
                                           id INT PRIMARY KEY AUTO_INCREMENT,
                                           id_cara INT NOT NULL,
                                           FOREIGN KEY (id_cara) REFERENCES t_equilateros(id)
    );

CREATE TABLE IF NOT EXISTS t_esferas(
                                        id INT PRIMARY KEY AUTO_INCREMENT,
                                        radio DOUBLE
);
