CREATE TABLE User (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL
);

CREATE TABLE Product (
    id INTEGER PRIMARY KEY,
    title TEXT NOT NULL
);

CREATE TABLE `Order` (
    id INTEGER PRIMARY KEY,
    userId INTEGER,
    productId INTEGER
);

INSERT INTO User(id, name) VALUES (1, 'Alice');
INSERT INTO User(id, name) VALUES (2, 'Bob');
INSERT INTO User(id, name) VALUES (3, 'Charlie');

INSERT INTO Product(id, title) VALUES (1, 'Laptop');
INSERT INTO Product(id, title) VALUES (2, 'Mouse');
INSERT INTO Product(id, title) VALUES (3, 'Keyboard');

INSERT INTO `Order`(id, userId, productId) VALUES (1, 1, 1);
INSERT INTO `Order`(id, userId, productId) VALUES (2, 2, 2);
INSERT INTO `Order`(id, userId, productId) VALUES (3, 3, 3);
