-- src/main/resources/schema.sql
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` VARCHAR(255) NOT NULL,
  `price` DECIMAL(10, 2) NOT NULL,
  `description` VARCHAR(1000),
  `category` VARCHAR(255) NOT NULL,
  `image_url` VARCHAR(255),
  `rating_rate` DECIMAL(2, 1),
  `rating_count` INT,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;
