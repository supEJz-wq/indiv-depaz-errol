-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 18, 2026 at 02:16 AM
-- Server version: 10.11.19-MariaDB
-- PHP Version: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `recording_studio_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `albums`
--

CREATE TABLE `albums` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `year` int(11) NOT NULL,
  `artist_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `albums`
--

INSERT INTO `albums` (`id`, `name`, `year`, `artist_id`) VALUES
(1, 'Cutterpillow', 1995, 1),
(2, 'Limasawa Street', 2019, 2),
(3, 'Atomic Bomb', 1997, 3),
(4, 'Buruguduystunstugudunstuy', 1997, 4),
(5, 'Malaya', 2017, 5),
(6, 'Pagsibol', 2021, 6),
(7, 'Kolorcoaster', 2024, 7),
(8, 'CLAPCLAPCLAP', 2019, 8),
(9, 'Capacities', 2007, 9),
(10, 'Maharot', 2006, 10);

-- --------------------------------------------------------

--
-- Table structure for table `artists`
--

CREATE TABLE `artists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `artists`
--

INSERT INTO `artists` (`id`, `name`) VALUES
(1, 'Eraserheads'),
(2, 'Ben&Be'),
(3, 'Rivermaya'),
(4, 'Parokya ni Edgar'),
(5, 'Moira Dela Torre'),
(6, 'SB19'),
(7, 'Maki'),
(8, 'IV Of Spades'),
(9, 'Up Dharma Down'),
(10, 'Kamikazee');

-- --------------------------------------------------------

--
-- Table structure for table `playlists`
--

CREATE TABLE `playlists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `date_created` timestamp NOT NULL DEFAULT current_timestamp(),
  `user_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlists`
--

INSERT INTO `playlists` (`id`, `name`, `date_created`, `user_id`) VALUES
(1, 'My OPM Favorites', '2026-12-18 01:13:10', 1),
(2, 'Late Night Chill', '2026-12-18 01:13:10', 2),
(3, 'Studio Master Mix', '2026-12-18 01:13:10', 3),
(4, 'Roadtrip Anthems', '2026-12-18 01:13:10', 4),
(5, 'Acoustic & Heartbreak', '2026-12-18 01:13:10', 5),
(6, 'P-Pop Workout', '2026-12-18 01:13:10', 6),
(7, 'Indie Hangout', '2026-12-18 01:13:10', 7),
(8, 'Throwback Pinoy Rock', '2026-12-18 01:13:10', 8),
(9, 'Rainy Day Sessions', '2026-12-18 01:13:10', 9),
(10, 'Weekend Jam', '2026-12-18 01:13:10', 10);

-- --------------------------------------------------------

--
-- Table structure for table `songs`
--

CREATE TABLE `songs` (
  `id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `length` varchar(10) NOT NULL,
  `album_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `songs`
--

INSERT INTO `songs` (`id`, `title`, `genre`, `length`, `album_id`) VALUES
(1, 'Ang Huling El Bimbo', 'Pinoy Rock', '7:29', 1),
(2, 'Kathang Isip', 'Folk Pop', '5:18', 2),
(3, '214', 'Alternative Rock', '4:31', 3),
(4, 'Harana', 'Pop Rock', '3:14', 4),
(5, 'Titibo-tibo', 'OPM Ballad', '3:52', 5),
(6, 'MAPA', 'P-Pop', '4:37', 6),
(7, 'Saan?', 'Indie Pop', '4:01', 7),
(8, 'Mundo', 'Funk Rock', '4:15', 8),
(9, 'Taya', 'Alternative Soul', '4:48', 9),
(10, 'Narda', 'Punk Rock', '4:07', 10);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(10) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `email`, `role`, `created_at`) VALUES
(1, 'juan_delacruz', '$2b$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'juan.delacruz@example.com', 'USER', '2026-12-18 01:11:36'),
(2, 'maria_santos', '$2b$10$7EqJtq98hPqEX7fNZaFWoOhi5a9z2k7Q1v8m4N6p0R2s5T7u9V1wK', 'maria.santos@example.com', 'USER', '2026-12-18 01:11:36'),
(3, 'admin_studio', '$2b$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'admin@recordingstudio.ph', 'USER', '2026-12-18 01:11:36'),
(4, 'miguel_reyes', '$2b$10$3euP7v2L9xC4mN8qR1tY6uW0zA5bD7eF9gH2jK4lM6nP8qR0sT2vW', 'miguel.reyes@example.com', 'USER', '2026-12-18 01:11:36'),
(5, 'sofia_mendoza', '$2b$10$5gH8jK2lM4nP6qR8sT0vW2xZ4aC6eG8iK0mO2qS4uW6yA8cE0gI2k', 'sofia.mendoza@example.com', 'USER', '2026-12-18 01:11:36'),
(6, 'carlos_bautista', '$2b$10$1aS3dF5gH7jK9lZ2xC4vB6nM8qW0eR2tY4uI6oP8aS0dF2gH4jK6l', 'carlos.bautista@example.com', 'USER', '2026-12-18 01:11:36'),
(7, 'isabel_garcia', '$2b$10$8zX6cV4bN2mK0jH8gF6dS4aP2oI0uY8tR6eW4qA2sD0fG8hJ6kL4z', 'isabel.garcia@example.com', 'USER', '2026-12-18 01:11:36'),
(8, 'paolo_aquino', '$2b$10$4qW2eR0tY8uI6oP4aS2dF0gH8jK6lZ4xC2vB0nM8qW6eR4tY2uI0o', 'paolo.aquino@example.com', 'USER', '2026-12-18 01:11:36'),
(9, 'camille_navarro', '$2b$10$6eR4tY2uI0oP8aS6dF4gH2jK0lZ8xC6vB4nM2qW0eR8tY6uI4oP2a', 'camille.navarro@example.com', 'USER', '2026-12-18 01:11:36'),
(10, 'gabriel_castro', '$2b$10$0pO8iU6yT4rE2wQ0aS8dF6gH4jK2lZ0xC8vB6nM4qW2eR0tY8uI6o', 'gabriel.castro@example.com', 'USER', '2026-12-18 01:11:36');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `albums`
--
ALTER TABLE `albums`
  ADD PRIMARY KEY (`id`),
  ADD KEY `artist_id` (`artist_id`);

--
-- Indexes for table `artists`
--
ALTER TABLE `artists`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `playlists`
--
ALTER TABLE `playlists`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_id` (`user_id`),
  ADD KEY `user_id_2` (`user_id`);

--
-- Indexes for table `songs`
--
ALTER TABLE `songs`
  ADD KEY `album_id` (`album_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `albums`
--
ALTER TABLE `albums`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `artists`
--
ALTER TABLE `artists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `playlists`
--
ALTER TABLE `playlists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `albums`
--
ALTER TABLE `albums`
  ADD CONSTRAINT `fk_albums_artists` FOREIGN KEY (`artist_id`) REFERENCES `artists` (`id`);

--
-- Constraints for table `playlists`
--
ALTER TABLE `playlists`
  ADD CONSTRAINT `fk_playlists_users` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Constraints for table `songs`
--
ALTER TABLE `songs`
  ADD CONSTRAINT `fk_songs_albums` FOREIGN KEY (`album_id`) REFERENCES `albums` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
