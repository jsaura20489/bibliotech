-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: bibliotech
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
-- Table structure for table `autors`
--

DROP TABLE IF EXISTS `autors`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `autors` (
  `id_autor` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `nacionalitat` varchar(60) DEFAULT 'Desconeguda',
  PRIMARY KEY (`id_autor`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `autors`
--

LOCK TABLES `autors` WRITE;
/*!40000 ALTER TABLE `autors` DISABLE KEYS */;
/*!40000 ALTER TABLE `autors` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalls_prestec`
--

DROP TABLE IF EXISTS `detalls_prestec`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalls_prestec` (
  `id_detall` int NOT NULL AUTO_INCREMENT,
  `id_prestec` int NOT NULL,
  `id_llibre` int NOT NULL,
  `data_devolucio_prevista` date NOT NULL,
  `data_devolucio_real` date DEFAULT NULL,
  PRIMARY KEY (`id_detall`),
  UNIQUE KEY `uq_prestec_llibre` (`id_prestec`,`id_llibre`),
  KEY `fk_detall_llibre` (`id_llibre`),
  CONSTRAINT `fk_detall_llibre` FOREIGN KEY (`id_llibre`) REFERENCES `llibres` (`id_llibre`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_detall_prestec` FOREIGN KEY (`id_prestec`) REFERENCES `prestecs` (`id_prestec`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalls_prestec`
--

LOCK TABLES `detalls_prestec` WRITE;
/*!40000 ALTER TABLE `detalls_prestec` DISABLE KEYS */;
/*!40000 ALTER TABLE `detalls_prestec` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `historic_moviments`
--

DROP TABLE IF EXISTS `historic_moviments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `historic_moviments` (
  `id_moviment` int NOT NULL AUTO_INCREMENT,
  `id_llibre` int NOT NULL,
  `tipus_moviment` varchar(20) NOT NULL,
  `data_hora` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_moviment`),
  KEY `fk_historic_llibre` (`id_llibre`),
  CONSTRAINT `fk_historic_llibre` FOREIGN KEY (`id_llibre`) REFERENCES `llibres` (`id_llibre`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_tipus_moviment` CHECK ((`tipus_moviment` in (_utf8mb4'PRESTEC',_utf8mb4'DEVOLUCIO')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `historic_moviments`
--

LOCK TABLES `historic_moviments` WRITE;
/*!40000 ALTER TABLE `historic_moviments` DISABLE KEYS */;
/*!40000 ALTER TABLE `historic_moviments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `llibres`
--

DROP TABLE IF EXISTS `llibres`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `llibres` (
  `id_llibre` int NOT NULL AUTO_INCREMENT,
  `titol` varchar(200) NOT NULL,
  `isbn` varchar(20) NOT NULL,
  `any_publicacio` int NOT NULL,
  `disponible` tinyint(1) NOT NULL DEFAULT '1',
  `id_autor` int NOT NULL,
  PRIMARY KEY (`id_llibre`),
  UNIQUE KEY `isbn` (`isbn`),
  KEY `fk_llibre_autor` (`id_autor`),
  CONSTRAINT `fk_llibre_autor` FOREIGN KEY (`id_autor`) REFERENCES `autors` (`id_autor`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_any_publicacio` CHECK ((`any_publicacio` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `llibres`
--

LOCK TABLES `llibres` WRITE;
/*!40000 ALTER TABLE `llibres` DISABLE KEYS */;
/*!40000 ALTER TABLE `llibres` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `prestecs`
--

DROP TABLE IF EXISTS `prestecs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `prestecs` (
  `id_prestec` int NOT NULL AUTO_INCREMENT,
  `data_prestec` date NOT NULL DEFAULT (curdate()),
  `estat` varchar(20) NOT NULL DEFAULT 'Actiu',
  `id_usuari` int NOT NULL,
  PRIMARY KEY (`id_prestec`),
  KEY `fk_prestec_usuari` (`id_usuari`),
  CONSTRAINT `fk_prestec_usuari` FOREIGN KEY (`id_usuari`) REFERENCES `usuaris` (`id_usuari`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_estat_prestec` CHECK ((`estat` in (_utf8mb4'Actiu',_utf8mb4'Retornat',_utf8mb4'Retardat')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `prestecs`
--

LOCK TABLES `prestecs` WRITE;
/*!40000 ALTER TABLE `prestecs` DISABLE KEYS */;
/*!40000 ALTER TABLE `prestecs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuaris`
--

DROP TABLE IF EXISTS `usuaris`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuaris` (
  `id_usuari` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `data_registre` date NOT NULL DEFAULT (curdate()),
  `data_naixement` date NOT NULL,
  PRIMARY KEY (`id_usuari`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuaris`
--

LOCK TABLES `usuaris` WRITE;
/*!40000 ALTER TABLE `usuaris` DISABLE KEYS */;
/*!40000 ALTER TABLE `usuaris` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-07 11:34:44
