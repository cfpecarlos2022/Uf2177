-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: centro_formacion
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
-- Table structure for table `alumnos`
--

DROP TABLE IF EXISTS `alumnos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `alumnos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `apellidos` varchar(150) NOT NULL,
  `edad` int NOT NULL,
  `curso` varchar(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=78 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `alumnos`
--

LOCK TABLES `alumnos` WRITE;
/*!40000 ALTER TABLE `alumnos` DISABLE KEYS */;
INSERT INTO `alumnos` VALUES (1,'Carlos','Arias',31,'SQL'),(2,'Ana','Martinez Ruiz',22,'Big Data'),(3,'Luis','Fernandez Diaz',28,'Bases de Datos'),(4,'Maria','Sanchez Romero',23,'Big Data'),(5,'Pedro','Lopez Moreno',30,'Programacion'),(6,'Lucia','Diaz Torres',26,'Bases de Datos'),(7,'Javier','Ruiz Castro',24,'Desarrollo Web'),(8,'Sofia','Navarro Gil',21,'Desarrollo Web'),(9,'Daniel','Morales Vega',27,'Programacion'),(10,'Elena','Ortega Martin',29,'Bases de Datos'),(11,'Carlos','Arias Miranda',31,'SQL'),(12,'David','Perez',32,'Java'),(13,'Carlos','Arias Miranda',31,'SQL'),(25,'Carlos','Arias',25,'SQL'),(77,'Ana','García',25,'JAVA');
/*!40000 ALTER TABLE `alumnos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cursos`
--

DROP TABLE IF EXISTS `cursos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cursos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `horas` int NOT NULL,
  `nivel` varchar(50) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cursos`
--

LOCK TABLES `cursos` WRITE;
/*!40000 ALTER TABLE `cursos` DISABLE KEYS */;
INSERT INTO `cursos` VALUES (1,'Programacion',120,'Intermedio'),(2,'Big Data',100,'Avanzado'),(3,'Bases de Datos',90,'Intermedio'),(4,'Desarrollo Web',150,'Inicial'),(5,'SQL',260,'Avanzado');
/*!40000 ALTER TABLE `cursos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `documentos_xml`
--

DROP TABLE IF EXISTS `documentos_xml`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `documentos_xml` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `contenido` longtext COLLATE utf8mb4_spanish_ci,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `documentos_xml`
--

LOCK TABLES `documentos_xml` WRITE;
/*!40000 ALTER TABLE `documentos_xml` DISABLE KEYS */;
INSERT INTO `documentos_xml` VALUES (1,'Alumno 1','<alumno>\n	<id>1</id>\n	<nombre>Carlos</nombre>\n	<apellidos>García López</apellidos>\n	<edad>25</edad>\n	<curso>Programacion</curso>\n</alumno>\n'),(2,'Alumno 1','<alumno><id>1</id><nombre>Carlos</nombre><apellidos>Garcia Lopez</apellidos><edad>25</edad><curso>Programacion</curso></alumno>'),(3,'Alumno 1','<alumno><id>1</id><nombre>Carlos</nombre><apellidos>Garcia Lopez</apellidos><edad>25</edad><curso>Programacion</curso></alumno>');
/*!40000 ALTER TABLE `documentos_xml` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `matriculas`
--

DROP TABLE IF EXISTS `matriculas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `matriculas` (
  `id` int NOT NULL AUTO_INCREMENT,
  `alumno_id` int NOT NULL,
  `curso_id` int NOT NULL,
  `fecha_matricula` date NOT NULL,
  `nota_final` decimal(4,2) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_matriculas_alumnos` (`alumno_id`),
  KEY `fk_matriculas_cursos` (`curso_id`),
  CONSTRAINT `fk_matriculas_alumnos` FOREIGN KEY (`alumno_id`) REFERENCES `alumnos` (`id`),
  CONSTRAINT `fk_matriculas_cursos` FOREIGN KEY (`curso_id`) REFERENCES `cursos` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `matriculas`
--

LOCK TABLES `matriculas` WRITE;
/*!40000 ALTER TABLE `matriculas` DISABLE KEYS */;
INSERT INTO `matriculas` VALUES (1,1,1,'2026-01-10',8.50),(2,2,2,'2026-01-12',9.00),(3,3,3,'2026-01-15',7.25),(4,4,2,'2026-01-18',8.75),(5,5,1,'2026-02-01',6.50),(6,6,3,'2026-02-03',NULL),(7,7,4,'2026-02-05',9.25),(8,8,4,'2026-02-07',8.00),(9,9,1,'2026-02-10',NULL),(10,10,3,'2026-02-12',7.75);
/*!40000 ALTER TABLE `matriculas` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-15 17:14:03
