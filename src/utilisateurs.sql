CREATE TABLE utilisateurs (
                              id SERIAL PRIMARY KEY,
                              nom VARCHAR(50),
                              prenom VARCHAR(50),
                              email VARCHAR(100)
);

INSERT INTO utilisateurs (nom, prenom, email) VALUES ('John', 'Doe', 'john.doe@example.com');
INSERT INTO utilisateurs (nom, prenom, email) VALUES ('Jane', 'Doe', 'jane.doe@example.com');
