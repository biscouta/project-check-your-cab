CREATE DATABASE IF NOT EXISTS autosuivi;
USE autosuivi;

CREATE TABLE IF NOT EXISTS vehicule (
    id INT AUTO_INCREMENT PRIMARY KEY,
    marque VARCHAR(100) NOT NULL,
    modele VARCHAR(100) NOT NULL,
    immatriculation VARCHAR(30) NOT NULL UNIQUE,
    annee INT NOT NULL,
    km_actuel INT NOT NULL,
    km_initial INT NOT NULL,
    date_ajout DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS type_entretien (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL UNIQUE,
    frequence_km INT NOT NULL DEFAULT 0,
    frequence_mois INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS entretien (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_entretien DATE NOT NULL,
    km INT NOT NULL,
    prix DECIMAL(10,2) NOT NULL DEFAULT 0,
    garage VARCHAR(150),
    vehicule_id INT NOT NULL,
    type_id INT NOT NULL,
    CONSTRAINT fk_entretien_vehicule FOREIGN KEY (vehicule_id)
        REFERENCES vehicule(id) ON DELETE CASCADE,
    CONSTRAINT fk_entretien_type FOREIGN KEY (type_id)
        REFERENCES type_entretien(id)
);
