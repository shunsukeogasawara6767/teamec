SET foreign_key_checks = 1;

USE teamdb;

INSERT INTO mst_user
(user_name, password, family_name, first_name, family_name_kana, first_name_kana, gender)
VALUES 
('taro@gmail.com', '111111', '山田', '太郎', 'やまだ', 'たろう', 0);

INSERT INTO mst_category (category_name, category_description) 
VALUES
('赤身魚', '赤身の魚を扱うカテゴリーです'),
('白身魚', '白身の魚を扱うカテゴリーです'),
('魚卵',   '魚卵（いくら・たらこ等）を扱うカテゴリーです');

INSERT INTO mst_product
(product_name, product_name_kana, product_description, category_id, price, image_full_path, release_date, release_company)
VALUES
('マグロ', 'まぐろ', '刺身・丼におすすめの定番赤身魚', 1, 1980, '/img/maguro.jpg', '2026/01/09', '魚匠'),
('カツオ', 'かつお', '香りの良い赤身魚。たたきにも最適',   1, 1480, '/img/katsuo.jpg', '2026/01/09', '魚匠'),

('タイ',   'たい',   '上品な旨味の白身魚。祝い膳にも',     2, 2200, '/img/tai.jpg',    '2026/01/09', '魚匠'),
('ヒラメ', 'ひらめ', '淡白で繊細な味わい。昆布締めも◎',   2, 2400, '/img/hirame.jpg', '2026/01/09', '魚匠'),

('いくら', 'いくら', 'ぷちぷち食感の醤油漬け魚卵',         3, 2980, '/img/ikura.jpg',  '2026/01/09', '魚匠'),
('たらこ', 'たらこ', 'ご飯に合う定番の魚卵。パスタにも',   3, 1280, '/img/tarako.jpg', '2026/01/09', '魚匠');