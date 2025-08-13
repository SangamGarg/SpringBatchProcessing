CREATE TABLE IF NOT EXISTS products
(
product_id int primary key,
title varchar(200),
description varchar(200),
price int,
discount int,
discounted_price double
);