CREATE TABLE inventory(product_id BIGINT PRIMARY KEY,quantity INTEGER NOT NULL CHECK(quantity>=0),version BIGINT NOT NULL DEFAULT 0);
INSERT INTO inventory(product_id,quantity) VALUES(1,25),(2,40),(3,15);
