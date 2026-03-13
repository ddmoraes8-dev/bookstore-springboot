INSERT INTO books (name, isbn, date_created, publication_house, category, price, stock) VALUES
('Clean Code', '9780132350884', NOW(), 'Prentice Hall', 'TECHNOLOGY', 149.90, 10),
('Effective Java', '9780134685991', NOW(), 'Addison-Wesley', 'TECHNOLOGY', 199.90, 8),
('Dune', '9780441172719', NOW(), 'Ace', 'SCIENCE_FICTION', 89.90, 12),
('Dracula', '9780486411095', NOW(), 'Dover Publications', 'HORROR', 59.90, 5),
('The Hobbit', '9780345339683', NOW(), 'Del Rey', 'FANTASY', 79.90, 7);

INSERT INTO customers (first_name, last_name, email, mobile_phone, address) VALUES
('Ana', 'Silva', 'ana.silva@example.com', '+55 11 99999-0001', 'Rua das Flores, 100 - São Paulo/SP'),
('Bruno', 'Costa', 'bruno.costa@example.com', '+55 21 98888-0002', 'Av. Atlântica, 200 - Rio de Janeiro/RJ'),
('Carla', 'Souza', 'carla.souza@example.com', '+55 31 97777-0003', 'Praça Sete, 300 - Belo Horizonte/MG');
