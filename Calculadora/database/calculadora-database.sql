CREATE DATABASE  IF NOT EXISTS `calculadora-proj` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `calculadora-proj`;
-- MySQL dump 10.13  Distrib 8.0.18, for Win64 (x86_64)
--
-- Host: localhost    Database: calculadora-proj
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
-- Table structure for table `detalle_calculo`
--

DROP TABLE IF EXISTS `detalle_calculo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_calculo` (
  `id_detalle` int NOT NULL AUTO_INCREMENT,
  `valor_literal` double DEFAULT NULL,
  `orden_secuencia` int NOT NULL,
  `historial_calculos_id_calculo` int NOT NULL,
  `operaciones_id_operacion` int DEFAULT NULL,
  `simbolos_variables_id_simbolo` int DEFAULT NULL,
  PRIMARY KEY (`id_detalle`),
  KEY `fk_detalle_calculo_historial_calculos_idx` (`historial_calculos_id_calculo`),
  KEY `fk_detalle_calculo_operaciones1_idx` (`operaciones_id_operacion`),
  KEY `fk_detalle_calculo_simbolos_variables1_idx` (`simbolos_variables_id_simbolo`),
  CONSTRAINT `fk_detalle_calculo_historial_calculos` FOREIGN KEY (`historial_calculos_id_calculo`) REFERENCES `historial_calculos` (`id_calculo`),
  CONSTRAINT `fk_detalle_calculo_operaciones1` FOREIGN KEY (`operaciones_id_operacion`) REFERENCES `operaciones` (`id_operacion`),
  CONSTRAINT `fk_detalle_calculo_simbolos_variables1` FOREIGN KEY (`simbolos_variables_id_simbolo`) REFERENCES `simbolos_variables` (`id_simbolo`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_calculo`
--

LOCK TABLES `detalle_calculo` WRITE;
/*!40000 ALTER TABLE `detalle_calculo` DISABLE KEYS */;
/*!40000 ALTER TABLE `detalle_calculo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `historial_calculos`
--

DROP TABLE IF EXISTS `historial_calculos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `historial_calculos` (
  `id_calculo` int NOT NULL AUTO_INCREMENT,
  `expresion_completa` varchar(255) NOT NULL,
  `resultado_numerico` double DEFAULT NULL,
  `resultado_formateado` varchar(100) NOT NULL,
  `estado` enum('EXITO','ERROR') NOT NULL,
  `fecha_operacion` datetime NOT NULL,
  `id_usuario` int NOT NULL,
  PRIMARY KEY (`id_calculo`),
  KEY `fk_historial_usuarios_idx` (`id_usuario`),
  CONSTRAINT `fk_historial_usuarios` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=66 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `historial_calculos`
--

LOCK TABLES `historial_calculos` WRITE;
/*!40000 ALTER TABLE `historial_calculos` DISABLE KEYS */;
INSERT INTO `historial_calculos` VALUES (4,'25*5',125,'125','EXITO','2026-12-06 22:07:30',1),(5,'√66',8.12403840463596,'8.1240384','EXITO','2026-12-06 22:07:46',1),(7,'58^π',346714.83927848877,'346714.83927849','EXITO','2026-12-06 22:08:01',1),(8,'8i+86+9i',NULL,'86 + 17i','EXITO','2026-12-06 22:08:17',1),(9,'-9+6',-3,'-3','EXITO','2026-12-06 22:08:33',1),(15,'5i-9i',NULL,'-4i','EXITO','2026-12-08 22:56:13',2),(16,'69*75',5175,'5175','EXITO','2026-12-08 23:08:19',2),(17,'√66',8.12403840463596,'8.1240384','EXITO','2026-12-08 23:08:27',2),(18,'√5000',70.71067811865476,'70.71067812','EXITO','2026-12-08 23:08:46',2),(19,'log(5',NULL,'Error: Falta paréntesis de cierre \')\'','ERROR','2026-12-08 23:08:55',2),(20,'log(55)',1.7403626894942439,'1.74036269','EXITO','2026-12-08 23:09:05',2),(21,'log(55)',1.7403626894942439,'1.74036269','EXITO','2026-12-08 23:09:17',2),(22,'ln(5)',1.6094379124341003,'1.60943791','EXITO','2026-12-08 23:09:27',2),(23,'ln(5)',1.6094379124341003,'1.60943791','EXITO','2026-12-08 23:09:41',2),(39,'5x+6a*2x*2a',NULL,'5x + 24xa^2','EXITO','2026-12-08 23:49:45',2),(40,'5x*2x+5a*2a',NULL,'10x^2 + 10a^2','EXITO','2026-12-08 23:51:20',2),(41,'5π*2',31.41592653589793,'31.41592654','EXITO','2026-12-08 23:52:15',2),(46,'5x*2x+5a*2a',NULL,'10x^2 + 10a^2','EXITO','2026-12-08 23:57:52',2),(47,'5x*2x+5a*2a',NULL,'10x^2 + 10a^2','EXITO','2026-12-08 23:57:58',2),(48,'5x*2x+5a*2a',NULL,'10x^2 + 10a^2','EXITO','2026-12-08 23:58:05',2),(49,'5x+6a*2x*2a',NULL,'5x + 24xa^2','EXITO','2026-12-08 23:58:08',2),(51,'log₆₆',NULL,'Error de sintaxis en la expresión','ERROR','2026-12-09 01:49:22',2),(52,'log₉₅₈(96)',0.664887021401221,'0.66488702','EXITO','2026-12-09 01:49:33',2),(53,'log₅₆(21)',0.7563370039767636,'0.756337','EXITO','2026-12-09 02:01:35',2),(54,'log₅₆(21)+2',2.7563370039767636,'2.756337','EXITO','2026-12-09 02:01:46',2),(55,'log₅₆(21)+2x',NULL,'0.756337 + 2x','EXITO','2026-12-09 02:01:58',2),(56,'log₃(12)',2.2618595071429146,'2.26185951','EXITO','2026-12-09 02:05:29',2),(58,'5x+2x*3a',NULL,'5x + 6xa','EXITO','2026-12-09 05:20:24',2),(59,'√66',8.12403840463596,'8.1240384','EXITO','2026-12-09 05:24:29',2),(60,'log₆₆(33)',0.8345574460809417,'0.83455745','EXITO','2026-12-09 05:24:40',2),(63,'√66',8.12403840463596,'8.1240384','EXITO','2026-12-09 05:26:03',2),(64,'5x+2x*3a',NULL,'5x + 6xa','EXITO','2026-12-09 05:26:10',2),(65,'5x+2x*3a',NULL,'5x + 6xa','EXITO','2026-12-09 05:27:12',2);
/*!40000 ALTER TABLE `historial_calculos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `operaciones`
--

DROP TABLE IF EXISTS `operaciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `operaciones` (
  `id_operacion` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) NOT NULL,
  `simbolo` varchar(10) NOT NULL,
  `categoria` varchar(25) NOT NULL,
  `cantidad_operandos` tinyint NOT NULL,
  PRIMARY KEY (`id_operacion`),
  UNIQUE KEY `simbolo_UNIQUE` (`simbolo`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `operaciones`
--

LOCK TABLES `operaciones` WRITE;
/*!40000 ALTER TABLE `operaciones` DISABLE KEYS */;
INSERT INTO `operaciones` VALUES (1,'Suma','+','Aritmética',2),(2,'Resta','-','Aritmética',2),(3,'Multiplicación','*','Aritmética',2),(4,'División','/','Aritmética',2),(5,'Potencia','^','Algebraica',2),(6,'Raíz cuadrada','√','Algebraica',1),(7,'Logaritmo base 10','log','Logarítmica',1),(8,'Logaritmo natural','ln','Logarítmica',1);
/*!40000 ALTER TABLE `operaciones` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `simbolos_variables`
--

DROP TABLE IF EXISTS `simbolos_variables`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `simbolos_variables` (
  `id_simbolo` int NOT NULL AUTO_INCREMENT,
  `identificador` varchar(15) NOT NULL,
  `tipo` enum('CONSTANTE','VARIABLE') NOT NULL,
  `valor_numerico` double NOT NULL,
  PRIMARY KEY (`id_simbolo`),
  UNIQUE KEY `identificador_UNIQUE` (`identificador`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `simbolos_variables`
--

LOCK TABLES `simbolos_variables` WRITE;
/*!40000 ALTER TABLE `simbolos_variables` DISABLE KEYS */;
INSERT INTO `simbolos_variables` VALUES (1,'π','CONSTANTE',3.141592653589793),(2,'e','CONSTANTE',2.718281828459045),(3,'a','VARIABLE',5);
/*!40000 ALTER TABLE `simbolos_variables` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `nombre_usuario` varchar(50) NOT NULL,
  `contrasena_hash` varchar(255) NOT NULL,
  `fecha_registro` datetime NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `nombre_usuario_UNIQUE` (`nombre_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,'usuario_principal','6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b','2026-12-05 22:18:40'),(2,'invitado','d4735e3a265e16eee03f59718b9b5d03019c07d8b6c51f90da3a666eec13ab35','2026-12-05 22:18:40');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'calculadora-proj'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-10 15:37:01
