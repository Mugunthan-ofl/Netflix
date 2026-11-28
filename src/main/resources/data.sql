INSERT INTO users (user_id, user_name, email) VALUES (1, 'Rahul', 'rahul@gmail.com');
INSERT INTO users (user_id, user_name, email) VALUES (2, 'Priya', 'priya@gmail.com');

INSERT INTO movie (movie_id, movie_name, genre, rating, user_id) VALUES (101, 'Interstellar', 'SciFi', 5, 1);
INSERT INTO movie (movie_id, movie_name, genre, rating, user_id) VALUES (102, 'Inception', 'SciFi', 4, 1);
INSERT INTO movie (movie_id, movie_name, genre, rating, user_id) VALUES (103, 'Joker', 'Drama', 5, 2);
INSERT INTO movie (movie_id, movie_name, genre, rating, user_id) VALUES (104, 'Titanic', 'Romance', 4, 2);

-- new records start after the sample ids
ALTER TABLE users AUTO_INCREMENT = 3;
ALTER TABLE movie AUTO_INCREMENT = 105;
