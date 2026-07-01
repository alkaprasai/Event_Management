-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: May 19, 2026 at 08:45 AM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `event_mgm`
--

-- --------------------------------------------------------

--
-- Table structure for table `booking`
--

CREATE TABLE `booking` (
  `booking_id` int(11) NOT NULL,
  `theme_name` varchar(100) NOT NULL,
  `event_type` varchar(50) NOT NULL,
  `booking_date` date NOT NULL,
  `booking_status` varchar(30) DEFAULT 'Pending',
  `description` text DEFAULT NULL,
  `created_by` int(11) DEFAULT NULL,
  `venue_id` int(11) DEFAULT NULL,
  `hold_payment` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `booking`
--

INSERT INTO `booking` (`booking_id`, `theme_name`, `event_type`, `booking_date`, `booking_status`, `description`, `created_by`, `venue_id`, `hold_payment`) VALUES
(62, 'A weds B', 'Engagement', '2026-05-19', 'Confirmed', 'Create a pleasant vibe with flowers and carpets.', 27, 33, NULL),
(63, 'Happy Birthday Prajita', 'Birthday', '2026-05-19', 'Cancelled', 'Bring cakes', 27, 22, NULL),
(64, 'Alka Wedding ', 'Wedding', '2026-05-20', 'Cancelled', 'Made wedding', 27, 33, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `booking_service`
--

CREATE TABLE `booking_service` (
  `booking_service_id` int(11) NOT NULL,
  `booking_id` int(11) NOT NULL,
  `service_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `booking_service`
--

INSERT INTO `booking_service` (`booking_service_id`, `booking_id`, `service_id`) VALUES
(20, 62, 4),
(21, 62, 2),
(22, 63, 4),
(23, 63, 3),
(24, 63, 2),
(25, 63, 1),
(26, 64, 4),
(27, 64, 3);

-- --------------------------------------------------------

--
-- Table structure for table `expense`
--

CREATE TABLE `expense` (
  `expense_id` int(11) NOT NULL,
  `booking_id` int(11) DEFAULT NULL,
  `expense_category` varchar(100) NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `expense_date` date NOT NULL,
  `description` text DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'Active'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `expense`
--

INSERT INTO `expense` (`expense_id`, `booking_id`, `expense_category`, `amount`, `expense_date`, `description`, `status`) VALUES
(65, 62, 'Photography, Catering', 320000.00, '2026-05-19', 'Create a pleasant vibe with flowers and carpets.', 'Active'),
(66, 63, 'Photography, Lighting & Sound, Catering, Decoration', 215000.00, '2026-05-19', 'Bring cakes', 'Inactive'),
(67, 64, 'Photography, Lighting & Sound', 300000.00, '2026-05-20', 'Made wedding', 'Inactive');

-- --------------------------------------------------------

--
-- Table structure for table `payment`
--

CREATE TABLE `payment` (
  `payment_id` int(11) NOT NULL,
  `expense_id` int(11) DEFAULT NULL,
  `amount_paid` decimal(10,2) NOT NULL,
  `payment_date` date NOT NULL,
  `payment_method` varchar(50) NOT NULL,
  `payment_status` varchar(30) DEFAULT 'Pending',
  `status` varchar(20) NOT NULL DEFAULT 'Active'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payment`
--

INSERT INTO `payment` (`payment_id`, `expense_id`, `amount_paid`, `payment_date`, `payment_method`, `payment_status`, `status`) VALUES
(75, 65, 352000.00, '2026-05-18', 'Card Payment', 'Paid', 'Active'),
(76, 66, 236500.00, '2026-05-19', 'Card Payment', 'Paid', 'Inactive'),
(77, 67, 330000.00, '2026-05-19', 'Card Payment', 'Paid', 'Inactive');

-- --------------------------------------------------------

--
-- Table structure for table `service`
--

CREATE TABLE `service` (
  `service_id` int(11) NOT NULL,
  `service_name` varchar(100) NOT NULL,
  `price` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `service`
--

INSERT INTO `service` (`service_id`, `service_name`, `price`) VALUES
(1, 'Decoration', 20000.00),
(2, 'Catering', 35000.00),
(3, 'Lighting & Sound', 15000.00),
(4, 'Photography', 25000.00);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `full_name` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `role` varchar(20) DEFAULT 'user',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `gender` varchar(20) DEFAULT NULL,
  `profile_pic` varchar(255) DEFAULT 'uploads/default.png',
  `address` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `full_name`, `email`, `phone`, `password`, `role`, `created_at`, `gender`, `profile_pic`, `address`) VALUES
(17, 'Ankit Pyakurel', 'ankitpyakurel12@gmail.com', '9845352233', '$2a$10$HdnmTu0OjIwrZLOXiiCEO.dtiKMBbjjkCfdPYr.4S0droiostFBg2', 'admin', '2026-05-15 17:56:18', 'Male', 'uploads/1779054235324_Screenshot 2026-05-18 at 2.58.41 AM.png', 'Kapan, Kathmandu'),
(25, 'Alka Prasai', 'alkaprasai@gmail.com', '9800000000', '$2a$10$JvGKsiPXCs1xO3UQBeHm8eTJhEcAjbiuSkKGGfGYe5inE7nwW3RGW', 'user', '2026-05-17 04:16:47', 'Female', '1778991407322_images.jpeg', 'Jhapa,Nepal'),
(27, 'Jayant Subedi', 'jayantsubedi@gmail.com', '9845352230', '$2a$12$L.BkcOvy9tHqO6fyX8p2qOrJV8wzy.xyiNQ/FOaFrq20cDMEWhN4G', 'user', '2026-05-18 17:10:31', 'Male', '1779124251201_download.jpeg', 'Chabhil, Kathmandu');

-- --------------------------------------------------------

--
-- Table structure for table `venue`
--

CREATE TABLE `venue` (
  `venue_id` int(11) NOT NULL,
  `venue_name` varchar(100) NOT NULL,
  `venue_location` varchar(150) NOT NULL,
  `capacity` int(11) NOT NULL,
  `venue_type` varchar(50) NOT NULL,
  `contact_number` varchar(20) DEFAULT NULL,
  `venue_image` varchar(255) DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'Active',
  `venue_charge` decimal(10,2) NOT NULL DEFAULT 65000.00,
  `description` text DEFAULT NULL,
  `features` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `venue`
--

INSERT INTO `venue` (`venue_id`, `venue_name`, `venue_location`, `capacity`, `venue_type`, `contact_number`, `venue_image`, `status`, `venue_charge`, `description`, `features`) VALUES
(16, 'Dhokaima Cafe Venue', 'Patan Dhoka, Lalitpur', 80, 'Outdoor', '9849215624', 'uploads/1779120365457_Dhokaima Cafe Venue.png', 'Active', 70000.00, 'Cozy heritage-style outdoor venue perfect for birthdays, engagement ceremonies, family gatherings, and cultural events with traditional Newari ambiance.', 'Free Parking\nOutdoor Seating\nTraditional Architecture\nDecoration Service\nLive Music Area'),
(17, 'The Garden Venue', 'Kathmandu', 90, 'Outdoor', '9800000012', 'uploads/1779120543527_The Garden Venue.png', 'Active', 85000.00, 'Elegant open garden venue suitable for intimate weddings, receptions, photoshoots, and evening parties.', 'Garden Lighting\nCatering Service\nSound System\nParking Area\nEvent Decoration'),
(18, 'Heritage Garden Venue', 'Sanepa, Lalitpur', 350, 'Outdoor', '9800000003', 'uploads/1779120811476_Heritage Garden Venue.jpg', 'Active', 150000.00, 'Beautiful outdoor event venue with spacious lawn area ideal for receptions, parties, and corporate gatherings.', 'Spacious Lawn\nFree WiFi\nCatering Area\nStage Setup\nBackup Power'),
(19, 'Amigos Garden Venue', 'Kathmandu', 300, 'Outdoor', '9800000008', 'uploads/1779120929051_Amigos Garden Venue.jpg', 'Active', 90000.00, 'Stylish outdoor venue designed for birthday parties, wedding events, musical nights, and social programs.', 'Open Garden\nDJ Setup\nParking Area\nLighting Decoration\nCatering Support'),
(20, 'Summit Hotel Venue', 'Kupondole, Lalitpur', 400, 'Hotel Hall', '9800000009', 'uploads/1779120999515_Summit Hotel Venue.jpg', 'Active', 140000.00, 'Premium hotel event hall offering elegant setup for conferences, weddings, seminars, and receptions.', 'Air Conditioning\nConference Setup\nProjector Support\nBuffet Service\nSecurity Service'),
(21, 'Heritage Palace Venue', 'Kathmandu', 450, 'Party Hall', '9800000005', 'uploads/1779121231731_Heritage Palace Venue.jpg', 'Active', 100000.00, 'Modern party venue with decorative interiors suitable for celebrations, corporate functions, and family programs.', 'Decoration Service\nLED Lighting\nMusic System\nDining Hall\nParking Facility'),
(22, 'Star Food & Banquet', 'Pepsicola, Kathmandu', 500, 'Banquet', '9851072629', 'uploads/1779121423357_Star Food & Banquet.jpg', 'Active', 120000.00, 'Spacious banquet venue offering complete wedding and event management facilities for medium-sized functions.', 'Catering Service\nBridal Room\nAir Conditioning\nStage Decoration\nParking Space'),
(23, 'Kathmandu Marriott', 'Naxal, Kathmandu', 700, 'Hotel Hall', '9800000002', 'uploads/1779121573669_Kathmandu Marriott.jpg', 'Active', 250000.00, 'Luxury five-star hotel venue with premium banquet halls for grand weddings, business conferences, and VIP events.', 'Luxury Interior\nValet Parking\nPremium Catering\nConference Hall\nBackup Generator'),
(24, 'Aloft Hotel', 'Thamel, Kathmandu', 500, 'Hotel Hall', '9800000023', 'uploads/1779121729398_Aloft Hotel.jpg', 'Active', 220000.00, 'Modern hotel event hall suitable for weddings, business events, fashion shows, and entertainment programs.', 'Rooftop Area\nAir Conditioning\nDJ System\nWiFi Access\nPremium Dining'),
(25, 'Imperial Banquet', 'Kathmandu', 800, 'Banquet', '9800000004', 'uploads/1779121839610_Imperial Banquet.jpg', 'Active', 180000.00, 'Large banquet venue with elegant decorations and full-service event management for large-scale gatherings.', 'Spacious Hall\nDecoration Team\nSound System\nBuffet Area\nParking Facility'),
(26, 'Silver Oak Banquet', 'Gairidhara, Kathmandu', 600, 'Banquet', '9800000006', 'uploads/1779121930367_Silver Oak Banquet.jpg', 'Active', 160000.00, 'Stylish banquet venue known for wedding receptions, engagement ceremonies, and formal celebrations.', 'Bridal Room\nEvent Lighting\nCatering Service\nSecurity Staff\nAC Hall'),
(27, 'Imperial Banquet Bhaktapur', 'Sallaghari, Bhaktapur', 700, 'Banquet', '9800000007', 'uploads/1779122002894_Imperial Banquet Bhaktapur.jpg', 'Active', 140000.00, 'Grand banquet venue with spacious dining and event arrangements ideal for weddings and corporate functions.', 'Spacious Parking\nDecoration Setup\nDining Area\nBackup Power\nEvent Coordination'),
(28, 'Star Banquet', 'Pepsicola, Kathmandu', 700, 'Banquet', '9800000010', 'uploads/1779122088400_Star Banquet.jpg', 'Active', 150000.00, 'Well-managed banquet hall suitable for large weddings, receptions, seminars, and entertainment events.', 'Full Catering\nAir Conditioning\nWedding Stage\nParking Space\nAudio System'),
(29, 'Hotel Shanker', 'Lazimpat, Kathmandu', 500, 'Hotel Hall', '9800000011', 'uploads/1779122144694_Hotel Shanker.jpg', 'Active', 200000.00, 'Heritage luxury hotel venue with classic architecture and premium hospitality services for elite events.', 'Luxury Dining\nConference Hall\nSwimming Pool Access\nValet Parking\nHigh-Speed WiFi'),
(30, 'Taaj Palace Banquet', 'Golfutar, Kathmandu', 600, 'Banquet', '9800000013', 'uploads/1779122234300_Taaj Palace Banquet.jpg', 'Active', 150000.00, 'Elegant banquet venue designed for weddings, receptions, family gatherings, and business events.', 'Buffet Service\nDecoration Setup\nGenerator Backup\nStage Lighting\nSpacious Hall'),
(31, 'Smart Durbar Banquet', 'Sankhapark, Kathmandu', 500, 'Banquet', '9800000014', 'uploads/1779122295068_Dwarika\'s Hotel.jpg', 'Active', 130000.00, 'Contemporary banquet hall offering quality event services with modern interiors and spacious seating.', 'Air Conditioning\nEvent Decoration\nCatering Support\nSecurity Service\nParking Facility'),
(32, 'Dwarika\'s Hotel', 'Battisputali, Kathmandu', 500, 'Hotel Hall', '9800000015', 'uploads/1779122423710_Dwarika\'s Hotel.jpg', 'Active', 300000.00, 'Premium heritage luxury hotel venue ideal for royal weddings, conferences, and high-end celebrations.', 'Heritage Architecture\nLuxury Dining\nSpa Access\nValet Parking\nVIP Lounge'),
(33, 'Hotel Yak & Yeti', 'Durbar Marg, Kathmandu', 600, 'Hotel Hall', '9800000016', 'uploads/1779122504997_Hotel Yak & Yeti.jpg', 'Active', 260000.00, 'Iconic luxury hotel venue with world-class banquet facilities for weddings, diplomatic meetings, and conferences.', 'Premium Hall\nLuxury Catering\nHigh Security\nConference Setup\nValet Parking'),
(34, 'Hyatt Regency', 'Boudha, Kathmandu', 800, 'Hotel Hall', '9800000017', 'uploads/1779122596851_Hyatt Regency.jpg', 'Active', 280000.00, 'Five-star luxury event venue with massive banquet space suitable for international conferences and grand weddings.', 'Luxury Ballroom\nProfessional Catering\nGarden Area\nSwimming Pool Access\nPremium Parking');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `booking`
--
ALTER TABLE `booking`
  ADD PRIMARY KEY (`booking_id`),
  ADD KEY `created_by` (`created_by`),
  ADD KEY `venue_id` (`venue_id`);

--
-- Indexes for table `booking_service`
--
ALTER TABLE `booking_service`
  ADD PRIMARY KEY (`booking_service_id`),
  ADD KEY `booking_id` (`booking_id`),
  ADD KEY `service_id` (`service_id`);

--
-- Indexes for table `expense`
--
ALTER TABLE `expense`
  ADD PRIMARY KEY (`expense_id`),
  ADD KEY `booking_id` (`booking_id`);

--
-- Indexes for table `payment`
--
ALTER TABLE `payment`
  ADD PRIMARY KEY (`payment_id`),
  ADD KEY `expense_id` (`expense_id`);

--
-- Indexes for table `service`
--
ALTER TABLE `service`
  ADD PRIMARY KEY (`service_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `email` (`email`),
  ADD UNIQUE KEY `phone` (`phone`);

--
-- Indexes for table `venue`
--
ALTER TABLE `venue`
  ADD PRIMARY KEY (`venue_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `booking`
--
ALTER TABLE `booking`
  MODIFY `booking_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=65;

--
-- AUTO_INCREMENT for table `booking_service`
--
ALTER TABLE `booking_service`
  MODIFY `booking_service_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- AUTO_INCREMENT for table `expense`
--
ALTER TABLE `expense`
  MODIFY `expense_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=68;

--
-- AUTO_INCREMENT for table `payment`
--
ALTER TABLE `payment`
  MODIFY `payment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=78;

--
-- AUTO_INCREMENT for table `service`
--
ALTER TABLE `service`
  MODIFY `service_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- AUTO_INCREMENT for table `venue`
--
ALTER TABLE `venue`
  MODIFY `venue_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=35;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `booking`
--
ALTER TABLE `booking`
  ADD CONSTRAINT `booking_ibfk_1` FOREIGN KEY (`created_by`) REFERENCES `users` (`user_id`) ON DELETE SET NULL,
  ADD CONSTRAINT `booking_ibfk_2` FOREIGN KEY (`venue_id`) REFERENCES `venue` (`venue_id`) ON DELETE SET NULL;

--
-- Constraints for table `booking_service`
--
ALTER TABLE `booking_service`
  ADD CONSTRAINT `booking_service_ibfk_1` FOREIGN KEY (`booking_id`) REFERENCES `booking` (`booking_id`),
  ADD CONSTRAINT `booking_service_ibfk_2` FOREIGN KEY (`service_id`) REFERENCES `service` (`service_id`);

--
-- Constraints for table `expense`
--
ALTER TABLE `expense`
  ADD CONSTRAINT `expense_ibfk_1` FOREIGN KEY (`booking_id`) REFERENCES `booking` (`booking_id`) ON DELETE CASCADE;

--
-- Constraints for table `payment`
--
ALTER TABLE `payment`
  ADD CONSTRAINT `payment_ibfk_1` FOREIGN KEY (`expense_id`) REFERENCES `expense` (`expense_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
