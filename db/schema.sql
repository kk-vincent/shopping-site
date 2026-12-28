USE shopping;

DROP TABLE IF EXISTS order_item;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS member;


CREATE TABLE member(
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  email VARCHAR(100) NOT NULL UNIQUE,
  name VARCHAR(100) NOT NULL 
);


CREATE TABLE orders(
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  member_id BIGINT NOT NULL,
  total_amount INT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'CREATED',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (member_id)REFERENCES member(id)
);

CREATE TABLE products(
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(100) NOT NULL ,
 price INT NOT NULL,
 stock INT NOT NULL,
 description VARCHAR(500)
);

CREATE TABLE order_item(
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  order_id BIGINT NOT NULL,
  product_id BIGINT NOT NULL,
  quantity INT NOT NULL,
  unit_price INT NOT NULL,
  FOREIGN KEY (order_id) REFERENCES orders(id),
  FOREIGN KEY (product_id) REFERENCES products(id) 
);

INSERT INTO member (email,name) VALUES('amy@example.com','王小美'),('ben@example.com','陳大明');
INSERT INTO products(name,price,stock,description)VALUES
  ('無線滑鼠',590,10,'2.4G 無線連線，附電池'),
  ('機械鍵盤',1990,1,'青軸，有線'),
  ('螢幕架',890,0,NULL);

SELECT * FROM member;
SELECT * FROM products;