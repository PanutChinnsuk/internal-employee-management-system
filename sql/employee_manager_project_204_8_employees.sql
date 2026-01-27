-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: employee_manager_project_204_8
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `employees`
--

DROP TABLE IF EXISTS `employees`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employees` (
  `employee_id` bigint NOT NULL AUTO_INCREMENT,
  `first_name` varchar(100) NOT NULL,
  `last_name` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `phone` varchar(50) NOT NULL,
  `address` varchar(255) NOT NULL,
  `gender` varchar(20) NOT NULL,
  `date_of_birth` date NOT NULL,
  `national_id` varchar(100) NOT NULL,
  `job_title` varchar(100) DEFAULT NULL,
  `employment_type` varchar(50) NOT NULL,
  `employment_status` varchar(50) NOT NULL,
  `hire_date` date NOT NULL,
  `termination_date` date DEFAULT NULL,
  `manager_id` bigint DEFAULT NULL,
  `department_id` bigint DEFAULT NULL,
  `salary` decimal(10,0) NOT NULL,
  `salary_type` varchar(50) DEFAULT NULL,
  `bank_account_number` varchar(100) NOT NULL,
  `tax_id_number` varchar(100) NOT NULL,
  `role` varchar(50) NOT NULL,
  `profile_photo_url` varchar(255) NOT NULL,
  `registration_date` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`employee_id`),
  UNIQUE KEY `email` (`email`),
  UNIQUE KEY `phone_UNIQUE` (`phone`),
  UNIQUE KEY `national_id_UNIQUE` (`national_id`),
  KEY `department_id` (`department_id`),
  KEY `manager_id` (`manager_id`),
  CONSTRAINT `employees_ibfk_1` FOREIGN KEY (`department_id`) REFERENCES `departments` (`department_id`),
  CONSTRAINT `employees_ibfk_2` FOREIGN KEY (`manager_id`) REFERENCES `employees` (`employee_id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employees`
--

LOCK TABLES `employees` WRITE;
/*!40000 ALTER TABLE `employees` DISABLE KEYS */;
INSERT INTO `employees` VALUES (4,'John','aaaa','john.doe@example.com','+363','123 Main Street, City, Country','MALE','1990-05-15','ass1234567890','Software Engineer','FULL_TIME','ON_LEAVE','2026-01-01',NULL,NULL,2,100000,'MONTHLY','ass123456789012','assTAX123456','MANAGER','newprofileUrl/whatever.shit','2025-12-14 12:21:01','2026-01-09 08:58:47'),(6,'Jane','Doe','jame.doe@example.com','+25363636363','123 Main Street, City, Country','MALE','1992-02-07','DC1234567','Software Tester','FULL_TIME','ACTIVE','2025-12-14',NULL,4,1,9999,'HOURLY','2950295252','TAX9992059252','EMPLOYEE','https://example.com/profiles/jane_doe.jpg','2025-12-14 13:42:24','2025-12-27 09:13:32'),(10,'TEST','SUBJECT','jWHAT@example.com','+242525252','123 Main Street, City, Country','MALE','1992-02-07','KO252','STESTE','FULL_TIME','ACTIVE','2025-12-15',NULL,4,NULL,25000,'HOURLY','2859825252','TAX999222059252','EMPLOYEE','https://example.com/profiles/jane_doe.jpg','2025-12-15 10:09:43','2025-12-20 08:04:16'),(12,'NEW_SQL','GS25JAHHH252GG','HHHHHHHHHH@example.com','+KKKKKKKKKK','12WWWWWWy','MALE','1500-05-01','ye2s','guy','PROBATION','ACTIVE','2025-12-23',NULL,NULL,NULL,0,NULL,'A2222','A23333','EMPLOYEE','AB2.jpg','2025-12-23 07:32:59','2026-01-14 13:24:09'),(13,'WWWWQL2','WWWWWWWWWW','WWWWWWWWW@example.com','+WWWWWWW','WWWWWW','MALE','1500-05-01','WWW','WWWW','PROBATION','TERMINATED','2025-12-23','2026-01-11',NULL,NULL,0,'MONTHLY','WWW','A2WWWWW3333','EMPLOYEE','AB2.jpg','2025-12-23 07:33:53','2026-01-11 00:11:38'),(14,'ass500','pe200','WWWWWWW@example.com','+WWWW','WWWW','MALE','1505-05-01','WW22','WWW','PROBATION','ACTIVE','2025-12-29',NULL,4,NULL,0,'MONTHLY','WW2W','A2WWW2WW3333','ADMIN','AB2.jpg','2025-12-29 07:10:22','2026-01-09 08:50:57'),(15,'W2W2','WW2WWWW','WW222WW@example.com','+WW555WW','WW255WW','MALE','1505-05-01','WW222222','WW222W','PROBATION','TERMINATED','2026-01-01','2026-01-07',4,NULL,0,NULL,'WW24422W','A2WWW242422WW3333','EMPLOYEE','AB2.jpg','2025-12-31 17:39:30','2026-01-06 22:41:29'),(16,'CODE_SUPER_ADMIN','EMPLOYEE','panut-c@rmutp.ac.th','+0866075911','Thailand','MALE','2006-05-20','1194552071147','Database Admin','FULL_TIME','ACTIVE','2026-01-09',NULL,NULL,NULL,125000,'MONTHLY','BANK_AC_02598252','TAX_ID_0259252252','ADMIN','Person.jpg','2026-01-08 22:57:07','2026-01-11 00:12:43'),(17,'CODE_HR','EMPLOYEE','example@email.com','+1234567890','1AAAAy','MALE','1990-01-01','119252147','Employee HR','FULL_TIME','ACTIVE','2026-01-09',NULL,4,2,75000,'MONTHLY','BANK_AC_2961052','TAX_ID_409872642','HR','PersonHR.jpg','2026-01-08 22:58:48','2026-01-09 08:38:07'),(18,'CODE_EMPLOYEE','PERSON','employee_person@rmutp.ac.th','+21924252','Thailand','MALE','2000-03-01','250025252621','Normal Employee','FULL_TIME','ACTIVE','2026-01-09',NULL,4,1,15000,'MONTHLY','BANK_AC_18620525','TAX_ID_97209521313','EMPLOYEE','Employee.jpg','2026-01-08 22:59:59','2026-01-09 08:22:52'),(19,'John','Doe','john.do2e@example.com','+12345678902','123 Main Street, City, Country','MALE','1990-01-01','1234567890','Software Engineer','FULL_TIME','ACTIVE','2026-01-01',NULL,4,2,5000,'MONTHLY','123456789012','TAX123456','EMPLOYEE','https://example.com/profile-photo.jpg','2026-01-09 08:45:23','2026-01-09 08:45:23'),(20,'Jo22hn','D22oe','jo22hn.do2e@example.com','+1234522678902','123 Ma2in Street, City, Country','MALE','1990-01-01','12342567890','Software Engineer','FULL_TIME','ACTIVE','2026-01-01',NULL,4,2,5000,'MONTHLY','1234526789012','TAX1223456','EMPLOYEE','https://example2.com/profile-photo.jpg','2026-01-11 05:31:27','2026-01-11 05:31:27'),(21,'Jo222hn','D222oe','jo222hn.do2e@example.com','+12342522678902','123 Ma2in Street, City, Country','MALE','1995-01-01','123425267890','Softw2are Engineer','FULL_TIME','ACTIVE','2026-01-01',NULL,4,2,50020,'MONTHLY','12345226789012','TAX12223456','EMPLOYEE','https://exa2mple2.com/profile-photo.jpg','2026-01-12 07:10:07','2026-01-12 07:10:07');
/*!40000 ALTER TABLE `employees` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-18 13:57:41
