-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: clinica_veterinaria
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `mascotas`
--

DROP TABLE IF EXISTS `mascotas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mascotas` (
  `id_mascota` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `tipo` varchar(30) NOT NULL,
  `raza` varchar(50) NOT NULL,
  `edad` int NOT NULL,
  `propietario` varchar(100) NOT NULL,
  PRIMARY KEY (`id_mascota`)
) ENGINE=InnoDB AUTO_INCREMENT=56 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mascotas`
--

LOCK TABLES `mascotas` WRITE;
/*!40000 ALTER TABLE `mascotas` DISABLE KEYS */;
INSERT INTO `mascotas` VALUES (1,'Luna','Perro','Labrador',4,'Carlos Arias'),(2,'Michi','Gato','Persa',2,'Ana López'),(3,'Rocky','Perro','Pastor Alemán',6,'Juan Pérez'),(4,'Piolín','Pájaro','Canario',1,'María Gómez'),(5,'Nala','Gato','Siamés',3,'Pedro Ruiz'),(6,'Luna','Perro','Labrador',4,'Carlos Arias'),(7,'Michi','Gato','Persa',2,'Ana López'),(8,'Rocky','Perro','Pastor Alemán',6,'Juan Pérez'),(9,'Nala','Gato','Siamés',3,'María Gómez'),(10,'Toby','Perro','Golden Retriever',5,'Pedro Ruiz'),(11,'Max','Perro','Caniche',7,'Laura Sánchez'),(12,'Simba','Gato','Maine Coon',2,'Antonio Martín'),(13,'Coco','Perro','Bulldog Francés',1,'Sofía Díaz'),(14,'Kira','Perro','Husky',4,'Lucía Torres'),(15,'Milo','Gato','Europeo',5,'Javier Romero'),(16,'Thor','Perro','Rottweiler',3,'Miguel Castro'),(17,'Lola','Gato','Angora',6,'Sara Moreno'),(18,'Zeus','Perro','Pastor Belga',2,'David Navarro'),(19,'Mia','Gato','Bengalí',1,'Paula Gil'),(20,'Bruno','Perro','Boxer',8,'Raúl Ortega'),(21,'Kiwi','Pájaro','Periquito',2,'Noelia Vega'),(22,'Pelusa','Conejo','Enano',3,'Claudia Ruiz'),(23,'Dana','Perro','Doberman',4,'Emma Prieto'),(24,'Leo','Gato','Siamés',7,'Álvaro Serrano'),(25,'Bobby','Perro','Beagle',2,'Marta León'),(26,'Nina','Gato','Persa',5,'Tomás Arias'),(27,'Rex','Perro','Labrador',6,'Cristina Mora'),(28,'Luky','Perro','Mestizo',3,'Pablo Cano'),(29,'Bella','Perro','Golden Retriever',2,'Elena Rubio'),(30,'Tom','Gato','Europeo',4,'Víctor Cruz'),(31,'Jack','Perro','Jack Russell',1,'Diana Flores'),(32,'Canela','Conejo','Belier',2,'Patricia Parra'),(33,'Sombra','Gato','Bombay',6,'Isabel Muñoz'),(34,'Duna','Perro','Husky',5,'Francisco Campos'),(35,'Pipo','Pájaro','Canario',1,'Natalia Ramos'),(36,'Ares','Perro','Pastor Alemán',7,'Adrián Santos'),(37,'Lía','Gato','Azul Ruso',3,'Rosa Herrera'),(38,'Chispa','Perro','Chihuahua',2,'Jaime Núñez'),(39,'Bimba','Perro','Cocker',4,'Verónica Rey'),(40,'Otto','Perro','Teckel',5,'Marcos Vidal'),(41,'Mora','Gato','Persa',8,'Silvia Martín'),(42,'Koko','Mono','Capuchino',4,'Iván Prieto'),(43,'Nube','Conejo','Cabeza de León',2,'Carla Jiménez'),(44,'Yako','Loro','Yaco',6,'Andrés Peña'),(45,'Tina','Perro','Caniche',3,'Julia Ferrer'),(46,'Gala','Gato','Maine Coon',1,'Hugo Molina'),(47,'Balu','Perro','San Bernardo',5,'Eva Lozano'),(48,'Pecas','Conejo','Enano',4,'Lorena García'),(49,'Rayo','Perro','Galgo',2,'Alejandro Torres'),(50,'Cleo','Gato','Esfinge',3,'Natalia Ponce'),(51,'Duque','Perro','Mastín',7,'Roberto Marín'),(52,'Luna II','Gato','Siamés',2,'Teresa Vega'),(53,'Fito','Hámster','Sirio',1,'Sergio Pérez'),(54,'Bongo','Perro','Bóxer',6,'Alicia Bravo'),(55,'Trufa','Gato','Europeo',4,'Daniel Cabrera');
/*!40000 ALTER TABLE `mascotas` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-03 18:19:44
