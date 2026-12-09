CREATE DATABASE IF NOT EXISTS centru_inchirieri_atv;
USE centru_inchirieri_atv;

CREATE TABLE clienti (
    id_client INT AUTO_INCREMENT PRIMARY KEY,
    nume VARCHAR(50),
    prenume VARCHAR(50),
    CNP CHAR(13),
    telefon VARCHAR(15),
    email VARCHAR(100),
    id_tip_plata INT,
    FOREIGN KEY (id_tip_plata) REFERENCES tipuri_plata(id_tip_plata)
);

CREATE TABLE tipatv (
    id_tip_atv INT AUTO_INCREMENT PRIMARY KEY,
    capacitate_cm3 INT,
    locuri INT
);

CREATE TABLE atvuri (
    id_atv INT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(50),
    model VARCHAR(50),
    an_fabricatie YEAR,
    id_tip_atv INT,
    stoc INT,
    pret_pe_zi DECIMAL(10,2),
    FOREIGN KEY (id_tip_atv) REFERENCES tipatv(id_tip_atv)
);

CREATE TABLE rezervari (
    id_rezervare INT AUTO_INCREMENT PRIMARY KEY,
    id_client INT,
    id_atv INT,
    data_inceput DATE,
    data_sfarsit DATE,
    pret_total DECIMAL(10,2),
    FOREIGN KEY (id_client) REFERENCES clienti(id_client),
    FOREIGN KEY (id_atv) REFERENCES atvuri(id_atv)
);

CREATE TABLE tipuri_plata (
    id_tip_plata INT AUTO_INCREMENT PRIMARY KEY,
    denumire VARCHAR(50) NOT NULL
);

INSERT INTO tipatv (capacitate_cm3, locuri) VALUES
(520, 2), (1000, 2), (570, 1), (1000, 2), (500, 2),
(1000, 2), (650, 1), (1000, 1), (600, 1), (600, 2);

INSERT INTO atvuri (marca, model, an_fabricatie, id_tip_atv, stoc, pret_pe_zi) VALUES
('CFMoto', 'CForce 520L', 2022, 1, 5, 350.00),
('Can-Am', 'Outlander 1000', 2023, 2, 3, 500.00),
('Polaris', 'Sportsman 570', 2021, 3, 4, 400.00),
('TGB', 'Blade 1000', 2023, 4, 2, 450.00),
('Segway', 'Snarler 500', 2022, 5, 6, 300.00),
('CFMoto', 'CForce 1000', 2023, 6, 3, 370.00),
('Can-Am', 'Renegade 650', 2022, 7, 2, 480.00),
('Polaris', 'Scrambler 1000', 2021, 8, 5, 320.00),
('TGB', 'Target 600', 2022, 9, 1, 460.00),
('Segway', 'Snarler 600', 2024, 10, 2, 550.00);

INSERT INTO clienti (nume, prenume, CNP, telefon, email) VALUES
('Popescu', 'Ion', '1234567890123', '0712345678', 'ion.popescu@email.com'),
('Ionescu', 'Maria', '2345678901234', '0723456789', 'maria.ionescu@email.com'),
('Georgescu', 'Andrei', '3456789012345', '0734567890', 'andrei.georgescu@email.com'),
('Dumitru', 'Elena', '4567890123456', '0745678901', 'elena.dumitru@email.com'),
('Stan', 'Cristina', '5678901234567', '0756789012', 'cristina.stan@email.com'),
('Vasilescu', 'Mihai', '6789012345678', '0767890123', 'mihai.vasilescu@email.com'),
('Enache', 'Gabriel', '7890123456789', '0778901234', 'gabriel.enache@email.com'),
('Iliescu', 'Ana', '8901234567890', '0789012345', 'ana.iliescu@email.com'),
('Matei', 'Florin', '9012345678901', '0790123456', 'florin.matei@email.com'),
('Petrescu', 'Laura', '0123456789012', '0701234567', 'laura.petrescu@email.com');

