CREATE DATABASE  IF NOT EXISTS `library_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `library_db`;
-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: localhost    Database: library_db
-- ------------------------------------------------------
-- Server version	8.0.39

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `book` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(255) DEFAULT NULL,
  `author` varchar(255) DEFAULT NULL,
  `publication_date` date DEFAULT NULL,
  `is_available` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `book`
--

LOCK TABLES `book` WRITE;
/*!40000 ALTER TABLE `book` DISABLE KEYS */;

INSERT INTO `book` VALUES
    (1,'Spring Boot in Action','Craig Walls','2015-11-01',1),
    (2,'To Kill a Mockingbird','Harper Lee','1960-07-11',1),
    (3,'1984','George Orwell','1949-06-08',0),
    (4,'The Pragmatic Programmer: Your Journey To Mastery','David Thomas, Andrew Hunt','1999-10-20',1),
    (5,'The Great Gatsby','F. Scott Fitzgerald','1925-04-10',1),
    (6,'The Catcher in the Rye','J.D. Salinger','1951-07-16',0),
    (7,'The Lord of the Rings','J.R.R. Tolkien','1954-07-29',1),
    (8,'Fahrenheit 451','Ray Bradbury','1953-10-19',1),
    (9,'Clean Code: A Handbook of Agile Software Craftsmanship','Robert C. Martin','2008-08-01',0),
    (10,'Cracking the Coding Interview','Gayle Laakmann McDowell','2015-07-01',1),
    (11,'The Hobbit','J.R.R. Tolkien','1937-09-21',1),
    (12,'Wuthering Heights','Emily Brontë','1847-12-01',0),
    (13,'Pride and Prejudice','Jane Austen','1813-01-28',1),
    (14,'Moby-Dick','Herman Melville','1851-10-18',1),
    (15,'The Alchemist','Paulo Coelho','1988-01-01',0),
    (16,'Brave New World','Aldous Huxley','1932-01-01',1),
    (17,'Don Quixote','Miguel de Cervantes','1605-01-16',1),
    (18,'The Shining','Stephen King','1977-01-28',0),
    (19,'The Picture of Dorian Gray','Oscar Wilde','1890-07-01',1),
    (20,'The Divine Comedy','Dante Alighieri','1472-01-01',1),
    (21,'Anna Karenina','Leo Tolstoy','1878-01-01',0),
    (22,'Great Expectations','Charles Dickens','1861-01-01',1),
    (23,'The Grapes of Wrath','John Steinbeck','1939-04-14',1),
    (24,'The Bell Jar','Sylvia Plath','1963-01-14',0),
    (25,'The Road','Cormac McCarthy','2006-09-26',1),
    (26,'Slaughterhouse-Five','Kurt Vonnegut','1969-03-31',1),
    (27,'Dune','Frank Herbert','1965-08-01',0),
    (28,'Invisible Man','Ralph Ellison','1952-01-01',1),
    (29,'A Clockwork Orange','Anthony Burgess','1962-08-14',1),
    (30,'Lord of the Flies','William Golding','1954-09-17',0),
    (31,'On the Road','Jack Kerouac','1957-09-05',1),
    (32,'A Tale of Two Cities','Charles Dickens','1859-04-30',1),
    (33,'The Scarlet Letter','Nathaniel Hawthorne','1850-03-16',0),
    (34,'Dracula','Bram Stoker','1897-05-26',1),
    (35,'The Chronicles of Narnia','C.S. Lewis','1950-10-16',1),
    (36,'Les Misérables','Victor Hugo','1862-01-01',0),
    (37,'The Count of Monte Cristo','Alexandre Dumas','1844-01-01',1),
    (38,'The Name of the Wind','Patrick Rothfuss','2007-03-27',1),
    (39,'The Way of Kings','Brandon Sanderson','2010-08-31',0),
    (40,'Mistborn: The Final Empire','Brandon Sanderson','2006-07-17',1),
    (41,'Harry Potter and the Sorcerer''s Stone','J.K. Rowling','1997-06-26',1),
    (42,'The Hitchhiker''s Guide to the Galaxy','Douglas Adams','1979-10-12',0),
    (43,'Good Omens','Terry Pratchett & Neil Gaiman','1990-05-01',1),
    (44,'The Color of Magic','Terry Pratchett','1983-01-01',1),
    (45,'War and Peace','Leo Tolstoy','1869-01-01',0),
    (46,'Jane Eyre','Charlotte Brontë','1847-10-16',1),
    (47,'One Hundred Years of Solitude','Gabriel García Márquez','1967-05-30',1),
    (48,'The Odyssey','Homer','1614-01-01',0),
    (49,'Crime and Punishment','Fyodor Dostoevsky','1866-01-01',1),
    (50,'Alice''s Adventures in Wonderland','Lewis Carroll','1865-11-26',1);

/*!40000 ALTER TABLE `book` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-08-28 17:10:15
