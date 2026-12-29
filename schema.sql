-- Recording Studio App - database schema (MariaDB / MySQL)
-- Import with:  mysql -u root -p < schema.sql
-- Creates database recording_studio_db with tables: artists, albums, songs, playlists, users (plus seed data).
-- Demo ADMIN account: admin_studio / password  (registered users get role USER; register your own account in the app).

CREATE DATABASE IF NOT EXISTS recording_studio_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE recording_studio_db;

/*M!999999\- enable the sandbox mode */ 

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
DROP TABLE IF EXISTS `albums`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `albums` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `year` int(11) NOT NULL,
  `artist_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `artist_id` (`artist_id`),
  CONSTRAINT `fk_albums_artists` FOREIGN KEY (`artist_id`) REFERENCES `artists` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `albums` WRITE;
/*!40000 ALTER TABLE `albums` DISABLE KEYS */;
INSERT INTO `albums` (`id`, `name`, `year`, `artist_id`, `is_archived`) VALUES (1,'DePazPogi',2026,1,0),
(2,'Limasawa Street',2019,2,0),
(3,'Atomic Bomb',1997,3,0),
(4,'Buruguduystunstugudunstuy',1997,4,0),
(6,'Pagsibol',2021,6,0),
(7,'Kolorcoaster',2024,7,0),
(8,'CLAPCLAPCLAP',2019,8,0),
(9,'Capacities',2007,9,0),
(10,'Maharot',2006,10,0),
(11,'ErrolALbum',2026,1,1),
(12,'SheshALbum',2026,1,1),
(13,'ShseshALbum',2026,1,1),
(14,'Kaya',2026,1,1),
(15,'Kaya',2026,1,0);
/*!40000 ALTER TABLE `albums` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `artists`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `artists` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `artists` WRITE;
/*!40000 ALTER TABLE `artists` DISABLE KEYS */;
INSERT INTO `artists` (`id`, `name`, `is_archived`) VALUES (1,'Eraserheads',0),
(2,'Ben&Be',0),
(3,'Rivermaya',0),
(4,'Parokya ni Edgar',0),
(5,'Moira Dela Torre',0),
(6,'SB19',0),
(7,'Maki',0),
(8,'IV Of Spades',0),
(9,'Up Dharma Down',0),
(10,'Kamikazee',0);
/*!40000 ALTER TABLE `artists` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `playlists`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `playlists` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `date_created` timestamp NOT NULL DEFAULT current_timestamp(),
  `user_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`),
  KEY `user_id_2` (`user_id`),
  CONSTRAINT `fk_playlists_users` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `playlists` WRITE;
/*!40000 ALTER TABLE `playlists` DISABLE KEYS */;
INSERT INTO `playlists` (`id`, `name`, `date_created`, `user_id`, `is_archived`) VALUES (1,'My OPM Favorites','2026-12-18 01:13:10',1,0),
(2,'Late Night Chill','2026-12-18 01:13:10',2,0),
(3,'Studio Master Mix','2026-12-18 01:13:10',3,0),
(4,'Roadtrip Anthems','2026-12-18 01:13:10',4,0),
(5,'Acoustic & Heartbreak','2026-12-18 01:13:10',5,0),
(6,'P-Pop Workout','2026-12-18 01:13:10',6,0),
(7,'Indie Hangout','2026-12-18 01:13:10',7,0),
(8,'Throwback Pinoy Rock','2026-12-18 01:13:10',8,0),
(9,'Rainy Day Sessions','2026-12-18 01:13:10',9,0),
(10,'Weekend Jam','2026-12-18 01:13:10',10,0);
/*!40000 ALTER TABLE `playlists` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `songs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `songs` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(150) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `length` varchar(10) NOT NULL,
  `album_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `album_id` (`album_id`),
  CONSTRAINT `fk_songs_albums` FOREIGN KEY (`album_id`) REFERENCES `albums` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `songs` WRITE;
/*!40000 ALTER TABLE `songs` DISABLE KEYS */;
INSERT INTO `songs` (`id`, `title`, `genre`, `length`, `album_id`, `is_archived`) VALUES (1,'DePazPogi','Pop','3:50',6,0),
(2,'Kathang Isip','Folk Pop','5:18',2,0),
(3,'214','Alternative Rock','4:31',3,0),
(4,'Harana','Pop Rock','3:14',4,0),
(6,'MAPA','P-Pop','4:37',6,0),
(7,'Saan?','Indie Pop','4:01',7,0),
(8,'Mundo','Funk Rock','4:15',8,0),
(9,'Taya','Alternative Soul','4:48',9,0),
(10,'Narda','Punk Rock','4:07',10,0),
(11,'DePaz','Pop','3:45',6,0),
(12,'Kayani','Pop','3:45',6,1),
(13,'Kayani','Pop','3:45',6,1),
(14,'asd','asd','3:43',1,0),
(15,'hi','asd','3:00',15,0),
(16,'pogiaw','asd','3:00',1,0);
/*!40000 ALTER TABLE `songs` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(10) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` (`id`, `username`, `password`, `email`, `role`, `created_at`) VALUES (1,'juan_delacruz','$2b$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','juan.delacruz@example.com','USER','2026-12-18 01:11:36'),
(2,'maria_santos','$2b$10$7EqJtq98hPqEX7fNZaFWoOhi5a9z2k7Q1v8m4N6p0R2s5T7u9V1wK','maria.santos@example.com','USER','2026-12-18 01:11:36'),
(3,'admin_studio','$2b$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi','admin@recordingstudio.ph','ADMIN','2026-12-18 01:11:36'),
(4,'miguel_reyes','$2b$10$3euP7v2L9xC4mN8qR1tY6uW0zA5bD7eF9gH2jK4lM6nP8qR0sT2vW','miguel.reyes@example.com','USER','2026-12-18 01:11:36'),
(5,'sofia_mendoza','$2b$10$5gH8jK2lM4nP6qR8sT0vW2xZ4aC6eG8iK0mO2qS4uW6yA8cE0gI2k','sofia.mendoza@example.com','USER','2026-12-18 01:11:36'),
(6,'carlos_bautista','$2b$10$1aS3dF5gH7jK9lZ2xC4vB6nM8qW0eR2tY4uI6oP8aS0dF2gH4jK6l','carlos.bautista@example.com','USER','2026-12-18 01:11:36'),
(7,'isabel_garcia','$2b$10$8zX6cV4bN2mK0jH8gF6dS4aP2oI0uY8tR6eW4qA2sD0fG8hJ6kL4z','isabel.garcia@example.com','USER','2026-12-18 01:11:36'),
(8,'paolo_aquino','$2b$10$4qW2eR0tY8uI6oP4aS2dF0gH8jK6lZ4xC2vB0nM8qW6eR4tY2uI0o','paolo.aquino@example.com','USER','2026-12-18 01:11:36'),
(9,'camille_navarro','$2b$10$6eR4tY2uI0oP8aS6dF4gH2jK0lZ8xC6vB4nM2qW0eR8tY6uI4oP2a','camille.navarro@example.com','USER','2026-12-18 01:11:36'),
(10,'gabriel_castro','$2b$10$0pO8iU6yT4rE2wQ0aS8dF6gH4jK2lZ0xC8vB6nM4qW2eR0tY8uI6o','gabriel.castro@example.com','USER','2026-12-18 01:11:36');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

