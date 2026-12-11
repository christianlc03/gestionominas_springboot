/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.20-12.3.4-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: gestionominas
-- ------------------------------------------------------
-- Server version	12.3.4-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*M!100616 SET @OLD_NOTE_VERBOSITY=@@NOTE_VERBOSITY, NOTE_VERBOSITY=0 */;

--
-- Current Database: `gestionominas`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `gestionominas` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_uca1400_ai_ci */;

USE `gestionominas`;

--
-- Table structure for table `empleados`
--

DROP TABLE IF EXISTS `empleados`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `empleados` (
  `id_empleado` int(11) NOT NULL AUTO_INCREMENT,
  `anyos_empleado` int(11) DEFAULT NULL,
  `categoria_empleado` int(11) DEFAULT NULL,
  `dni_empleado` varchar(255) DEFAULT NULL,
  `nombre_empleado` varchar(255) DEFAULT NULL,
  `sexo_empleado` varchar(1) DEFAULT NULL,
  PRIMARY KEY (`id_empleado`),
  UNIQUE KEY `UKdxxy4xdpfrprcg1r1sini5vnh` (`dni_empleado`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `empleados`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `empleados` WRITE;
/*!40000 ALTER TABLE `empleados` DISABLE KEYS */;
INSERT INTO `empleados` VALUES
(1,8,3,'12345678Z','Antonio García López','H'),
(2,15,5,'23456789D','María Fernández Ruiz','M'),
(3,1,1,'34567891H','José Martínez Sánchez','H'),
(4,4,2,'45678912S','Laura Gómez Pérez','M'),
(5,10,4,'56789123F','Carlos Rodríguez Díaz','H'),
(6,7,3,'67891234H','Ana Jiménez Moreno','M'),
(7,3,2,'78912345N','Manuel Álvarez Romero','H'),
(8,0,1,'89123456C','Lucía Torres Navarro','M'),
(9,20,5,'11111111H','David Domínguez Gil','H'),
(10,12,4,'22222222J','Carmen Vázquez Serrano','M'),
(11,6,3,'33333333P','Javier Ramos Castro','H'),
(12,2,2,'44444444A','Isabel Ortega Molina','M'),
(13,1,1,'55555555K','Francisco Delgado Marín','H'),
(14,9,4,'66666666Q','Marta Suárez Iglesias','M'),
(15,18,5,'77777777B','Pablo Medina Cortés','H'),
(16,5,3,'88888888Y','Elena Castillo Ortiz','M'),
(17,3,2,'99999999R','Sergio Prieto Vega','H'),
(18,0,1,'10101010P','Rocío Herrera Campos','M'),
(19,11,4,'20202020Q','Alberto Peña Cabrera','H'),
(20,7,3,'30303030R','Patricia Flores Reyes','M');
/*!40000 ALTER TABLE `empleados` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `nomina`
--

DROP TABLE IF EXISTS `nomina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `nomina` (
  `nomina_id` int(11) NOT NULL AUTO_INCREMENT,
  `sueldo` double DEFAULT NULL,
  `empleado_dni` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`nomina_id`),
  UNIQUE KEY `UKox6u18icloekgsx13ri3m67q9` (`empleado_dni`),
  CONSTRAINT `FKowwbq5b7bd23jgw5hw7xl61nw` FOREIGN KEY (`empleado_dni`) REFERENCES `empleados` (`dni_empleado`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `nomina`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `nomina` WRITE;
/*!40000 ALTER TABLE `nomina` DISABLE KEYS */;
INSERT INTO `nomina` VALUES
(1,130000,'12345678Z'),
(2,205000,'23456789D'),
(3,55000,'34567891H'),
(4,90000,'45678912S'),
(5,160000,'56789123F'),
(6,125000,'67891234H'),
(7,85000,'78912345N'),
(8,50000,'89123456C'),
(9,230000,'11111111H'),
(10,170000,'22222222J'),
(11,120000,'33333333P'),
(12,80000,'44444444A'),
(13,55000,'55555555K'),
(14,155000,'66666666Q'),
(15,220000,'77777777B'),
(16,115000,'88888888Y'),
(17,85000,'99999999R'),
(18,50000,'10101010P'),
(19,165000,'20202020Q'),
(20,125000,'30303030R');
/*!40000 ALTER TABLE `nomina` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Dumping events for database 'gestionominas'
--

--
-- Dumping routines for database 'gestionominas'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*M!100616 SET NOTE_VERBOSITY=@OLD_NOTE_VERBOSITY */;

-- Dump completed on 2026-12-11 11:08:29
