-- CREATE DATABASE VaccinationDB;
-- USE VaccinationDB;

-- CREATE TABLE tbLogin(
--     Username VARCHAR(50) PRIMARY KEY,
--     Password VARCHAR(100) NOT NULL
-- );

-- CREATE TABLE tbCenter(
--     CenterID INT AUTO_INCREMENT PRIMARY KEY,
--     Name VARCHAR(100) NOT NULL,
--     Address VARCHAR(200),
--     Phone VARCHAR(15),
--     Email VARCHAR(100),
--     InchargeName VARCHAR(100),
--     Timings VARCHAR(50)
-- );

-- CREATE TABLE tbMedicine(
--     MedicineID INT AUTO_INCREMENT PRIMARY KEY,
--     CompanyName VARCHAR(100),
--     MedicineName VARCHAR(100),
--     DOI DATE,
--     DOE DATE,
--     Quantity INT
-- );

-- CREATE TABLE tbCitizen(
--     CitizenID INT AUTO_INCREMENT PRIMARY KEY,
--     Name VARCHAR(100),
--     Fname VARCHAR(100),
--     Address VARCHAR(200),
--     Phone VARCHAR(15),
--     Email VARCHAR(100),
--     Aadhar VARCHAR(12) UNIQUE,
--     DOR DATE
-- );

-- CREATE TABLE tbDosage(
--     DosageID INT AUTO_INCREMENT PRIMARY KEY,
--     CenterID INT,
--     CitizenID INT,
--     MedicineID INT,
--     DOVOne DATE,
--     TimeOne TIME,
--     NextDate DATE,
--     DOVTwo DATE,
--     TimeTwo TIME,

--     CONSTRAINT FK_Dosage_Center FOREIGN KEY (CenterID) REFERENCES tbCenter(CenterID),

--     CONSTRAINT FK_Dosage_Citizen FOREIGN KEY (CitizenID) REFERENCES tbCitizen(CitizenID),

--     CONSTRAINT FK_Dosage_Medicine FOREIGN KEY (MedicineID) REFERENCES tbMedicine(MedicineID));

-- CREATE TABLE tbCertificate(
--     CertificateID INT AUTO_INCREMENT PRIMARY KEY,
--     DosageID INT,
--     IssueDate DATE,
--     CertiNo VARCHAR(50) UNIQUE,
--     Status VARCHAR(30),

--     CONSTRAINT FK_Certificate_Dosage FOREIGN KEY (DosageID) REFERENCES tbDosage(DosageID));

-- CREATE TABLE tbFeedback(
--     FeedbackID INT AUTO_INCREMENT PRIMARY KEY,
--     CitizenID INT,
--     DOF DATE,
--     Remarks VARCHAR(255),
--     ActionDetails VARCHAR(255),
--     Status VARCHAR(30),

--     CONSTRAINT FK_Feedback_Citizen FOREIGN KEY (CitizenID) REFERENCES tbCitizen(CitizenID));

-- USE VaccinationDB; 
-- INSERT INTO tbLogin VALUES ('Bhumi','center123');
-- INSERT INTO tbLogin VALUES ('Divya Sharma','1center456');
-- INSERT INTO tbLogin VALUES ('Harshita Gupta','harsh123');
-- INSERT INTO tbLogin VALUES ('Shashank Sharma','ss456');
-- INSERT INTO tbLogin VALUES ('Sanyam','user1234');
-- INSERT INTO tbLogin VALUES ('Rishab','iamrishu00');
-- INSERT INTO tbLogin VALUES ('Priya Mehta','priya123');
-- INSERT INTO tbLogin VALUES ('Aira','pass098');
-- INSERT INTO tbLogin VALUES ('Tina Raychand','guest123');

-- SELECT * FROM tbLogin;

-- INSERT INTO tbCenter(Name,Address,Phone,Email,InchargeName,Timings) VALUES
-- ('Civil Hospital Karnal','Karnal','9876500001','civil1@gmail.com','Dr.Amit Rao','9 AM - 5 PM'),
-- ('CHC Panipat','Panipat','9876500002','chc2@gmail.com','Dr.Rajesh Khanna','8 AM - 4 PM'),
-- ('PHC Sonipat','Sonipat','9876500003','phc3sonipat@gmail.com','Dr.Neha Bansal','9 AM - 6 PM'),
-- ('ESI Hospital','Kurukshetra','9876500004','esihospital4@gmail.com','Dr.Karan Kumar','10 AM - 5 PM'),
-- ('District Hospital','Ambala','9876500005','dhambala5@gmail.com','Dr.Priya Singh','8 AM - 3 PM'),
-- ('Community Health Centre','Yamunanagar','9876500006','communitycentre6@gmail.com','Dr.Mohit Chaudhary','9 AM - 4 PM'),
-- ('Metro Hospital','Delhi','9876500007','metrohos@gmail.com','Dr.Ritu Kumari','9 AM - 7 PM'),
-- ('City Care Hospital','Chandigarh','9876500008','citycare@gmail.com','Dr.Suman Bajwa','8 AM - 6 PM'),
-- ('General Hospital','Rohtak','9876500009','general@gmail.com','Dr.Deepak Mehla','9 AM - 5 PM'),
-- ('Apollo Clinic','Gurugram','9876500010','apollo@gmail.com','Dr.Pooja Sharma','10 AM - 6 PM');

-- SELECT * FROM tbCenter;

-- INSERT INTO tbMedicine(CompanyName,MedicineName,DOI,DOE,Quantity) VALUES 
-- ('Serum Institute','Covishield','2024-01-01','2025-12-31',500),
-- ('Bharat Biotech','Covaxin','2024-01-05','2025-12-31',450),
-- ('Pfizer','Pfizer Vaccine','2024-02-01','2025-11-30',350),
-- ('Moderna','Moderna Vaccine','2024-02-10','2025-10-31',400),
-- ('Sputnik','Sputnik V','2024-03-01','2025-09-30',250),
-- ('Zydus','ZyCoV-D','2024-03-15','2025-12-15',300),
-- ('Johnson','Janssen','2024-04-01','2025-12-01',280),
-- ('Novavax','Novavax','2024-04-20','2025-11-15',320),
-- ('AstraZeneca','AZ Vaccine','2024-05-01','2025-10-01',290),
-- ('Biological E','Corbevax','2024-05-15','2025-12-31',450);

-- SELECT * FROM tbMedicine;

-- INSERT INTO tbCitizen(Name,Fname,Address,Phone,Email,Aadhar,DOR) VALUES 
-- ('Rahul','Suresh','Karnal','9876501001','rahul@gmail.com','111122223333','2024-01-10'),
-- ('Divya','Mahesh','Panipat','9876501002','priya@gmail.com','111122223334','2024-01-11'),
-- ('Amit','Ramesh','Sonipat','9876501003','amit@gmail.com','111122223335','2024-01-12'),
-- ('SNeha','Rajesh','Delhi','9876501004','neha@gmail.com','111122223336','2024-01-13'),
-- ('Karan','Mohan','Rohtak','9876501005','karan@gmail.com','111122223337','2024-01-14'),
-- ('Pooja','Naresh','Ambala','9876501006','pooja@gmail.com','111122223338','2024-01-15'),
-- ('Ritika','Sunil','Hisar','9876501007','ritika@gmail.com','111122223339','2024-01-16'),
-- ('Vikas','Anil','Kurukshetra','9876501008','vikas@gmail.com','111122223340','2024-01-17'),
-- ('Simran','Ajay','Yamunanagar','9876501009','simran@gmail.com','111122223341','2024-01-18'),
-- ('Golu','Rakesh','Chandigarh','9876501010','golu@gmail.com','111122223342','2024-01-19');

-- SELECT * FROM tbCitizen;

-- INSERT INTO tbDosage(CenterID,CitizenID,MedicineID,DOVOne,TimeOne,NextDate,DOVTwo,TimeTwo) VALUES
-- (1,1,1,'2024-01-15','09:00:00','2024-02-15','2024-02-15','09:00:00'),
-- (2,2,2,'2024-01-16','10:00:00','2024-02-16','2024-02-16','10:00:00'),
-- (3,3,3,'2024-01-17','11:00:00','2024-02-17','2024-02-17','11:00:00'),
-- (4,4,4,'2024-01-18','09:30:00','2024-02-18','2024-02-18','09:30:00'),
-- (5,5,5,'2024-01-19','10:30:00','2024-02-19','2024-02-19','10:30:00'),
-- (6,6,6,'2024-01-20','11:30:00','2024-02-20','2024-02-20','11:30:00'),
-- (7,7,7,'2024-01-21','09:15:00','2024-02-21','2024-02-21','09:15:00'),
-- (8,8,8,'2024-01-22','10:15:00','2024-02-22','2024-02-22','10:15:00'),
-- (9,9,9,'2024-01-23','11:15:00','2024-02-23','2024-02-23','11:15:00'),
-- (10,10,10,'2024-01-24','09:45:00','2024-02-24','2024-02-24','09:45:00');

-- SELECT * FROM tbDosage;

-- INSERT INTO tbCertificate(DosageID,IssueDate,CertiNo,Status) VALUES
-- (1,'2024-02-16','CERT1001','Issued'),
-- (2,'2024-02-17','CERT1002','Issued'),
-- (3,'2024-02-18','CERT1003','Issued'),
-- (4,'2024-02-19','CERT1004','Issued'),
-- (5,'2024-02-20','CERT1005','Issued'),
-- (6,'2024-02-21','CERT1006','Issued'),
-- (7,'2024-02-22','CERT1007','Issued'),
-- (8,'2024-02-23','CERT1008','Issued'),
-- (9,'2024-02-24','CERT1009','Issued'),
-- (10,'2024-02-25','CERT1010','Issued');

-- SELECT * FROM tbCertificate;

-- INSERT INTO tbFeedback(CitizenID,DOF,Remarks,ActionDetails,Status) VALUES
-- (1,'2024-02-20','Excellent Service','No Action Required','Closed'),
-- (2,'2024-02-21','Good Staff','Appreciated','Closed'),
-- (3,'2024-02-22','Waiting Time High','Queue Improved','Resolved'),
-- (4,'2024-02-23','Clean Environment','No Action Required','Closed'),
-- (5,'2024-02-24','Need More Chairs','Extra Chairs Arranged','Resolved'),
-- (6,'2024-02-25','Very Helpful Staff','Appreciation Given','Closed'),
-- (7,'2024-02-26','Medicine Available','No Action Required','Closed'),
-- (8,'2024-02-27','Washroom Needs Cleaning','Cleaning Done','Resolved'),
-- (9,'2024-02-28','Excellent Management','No Action Required','Closed'),
-- (10,'2024-02-29','Overall Satisfied','Feedback Recorded','Closed');

-- SELECT * FROM tbFeedback;


-- USE VaccinationDB;

-- CREATE VIEW vwCitizenDosage AS SELECT
--     c.CitizenID,
--     c.Name,
--     c.Phone,
--     m.MedicineName,
--     d.DOVOne,
--     d.DOVTwo,
--     d.NextDate
-- FROM tbCitizen c JOIN tbDosage d ON c.CitizenID = d.CitizenID JOIN tbMedicine m ON d.MedicineID = m.MedicineID;
-- SELECT * FROM vwCitizenDosage;

-- CREATE VIEW vwCertificate AS SELECT
--     c.CertificateID,
--     ct.Name,
--     m.MedicineName,
--     c.CertiNo,
--     c.IssueDate,
--     c.Status
-- FROM tbCertificate c JOIN tbDosage d ON c.DosageID = d.DosageID JOIN tbCitizen ct ON d.CitizenID = ct.CitizenID JOIN tbMedicine m ON d.MedicineID = m.MedicineID;
-- SELECT * FROM vwCertificate;

-- CREATE VIEW vwCenterDetails AS SELECT
-- CenterID,
-- Name,
-- Phone,
-- Email,
-- InchargeName,
-- Timings FROM tbCenter;
-- SELECT * FROM vwCenterDetails;


-- DELIMITER $$
-- CREATE TRIGGER trgMedicine_Insert
-- BEFORE INSERT
-- ON tbMedicine
-- FOR EACH ROW
-- BEGIN
--     IF NEW.Quantity < 0 THEN
--         SIGNAL SQLSTATE '45000'
--         SET MESSAGE_TEXT = 'Quantity cannot be negative';
--     END IF;
-- END $$
-- DELIMITER ;

-- INSERT INTO tbMedicine (CompanyName,MedicineName,DOI,DOE,Quantity)
-- VALUES ('ABC','Test Medicine','2024-01-01','2025-01-01',-10);

-- DELIMITER $$
-- CREATE TRIGGER trgCitizen_Aadhar
-- BEFORE INSERT
-- ON tbCitizen
-- FOR EACH ROW
-- BEGIN
--     IF EXISTS(
--         SELECT *
--         FROM tbCitizen
--         WHERE Aadhar = NEW.Aadhar
--     )
--     THEN
--         SIGNAL SQLSTATE '45000'
--         SET MESSAGE_TEXT='Aadhar Number Already Exists';
--     END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE TRIGGER trgFeedback_Status
-- BEFORE INSERT
-- ON tbFeedback
-- FOR EACH ROW
-- BEGIN
--     IF NEW.Status IS NULL
--     OR NEW.Status='' THEN
--         SET NEW.Status='Pending';
--     END IF;
-- END $$
-- DELIMITER ;

-- INSERT INTO tbFeedback
-- (CitizenID,DOF,Remarks,ActionDetails,Status) VALUES (1,'2024-06-15','Good Service','No Action','');


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertLogin(
-- IN pUsername VARCHAR(50),
-- IN pPassword VARCHAR(100)
-- )
-- BEGIN
-- IF TRIM(pUsername)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Username cannot be empty';
-- ELSEIF LENGTH(pPassword)<6 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Password must be at least 6 characters';
-- ELSEIF EXISTS(
-- SELECT * FROM tbLogin
-- WHERE Username=pUsername
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Username already exists';

-- ELSE
-- INSERT INTO tbLogin(Username,Password)
-- VALUES(pUsername,pPassword);
-- END IF;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateLogin(
-- IN pUsername VARCHAR(50),
-- IN pPassword VARCHAR(100)
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbLogin
-- WHERE Username=pUsername
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Username not found';

-- ELSEIF LENGTH(pPassword)<6 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Password must be at least 6 characters';

-- ELSE
-- UPDATE tbLogin
-- SET Password=pPassword
-- WHERE Username=pUsername;
-- END IF;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteLogin(
-- IN pUsername VARCHAR(50)
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbLogin
-- WHERE Username=pUsername
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Username does not exist';
-- ELSE
-- DELETE FROM tbLogin
-- WHERE Username=pUsername;
-- END IF;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertCenter(
-- IN pName VARCHAR(100),
-- IN pAddress VARCHAR(200),
-- IN pPhone VARCHAR(15),
-- IN pEmail VARCHAR(100),
-- IN pInchargeName VARCHAR(100),
-- IN pTimings VARCHAR(50)
-- )
-- BEGIN

-- IF TRIM(pName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Center Name cannot be empty';

-- ELSEIF LENGTH(pPhone)<>10 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Phone Number must be 10 digits';

-- ELSEIF pEmail NOT LIKE '%@%.%' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Email Address';

-- ELSE
-- INSERT INTO tbCenter
-- (Name,Address,Phone,Email,InchargeName,Timings)
-- VALUES
-- (pName,pAddress,pPhone,pEmail,pInchargeName,pTimings);
-- END IF;
-- END $$
-- DELIMITER ;
-- CALL prcInsertCenter('Civil Hospital','Karnal','9876543210','civil@gmail.com','Dr. Sharma','9 AM - 5 PM');

-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateCenter(
-- IN pCenterID INT,
-- IN pName VARCHAR(100),
-- IN pAddress VARCHAR(200),
-- IN pPhone VARCHAR(15),
-- IN pEmail VARCHAR(100),
-- IN pInchargeName VARCHAR(100),
-- IN pTimings VARCHAR(50)
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbCenter
-- WHERE CenterID=pCenterID
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Center ID not found';

-- ELSEIF LENGTH(pPhone)<>10 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Phone Number must be 10 digits';

-- ELSEIF pEmail NOT LIKE '%@%.%' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Email Address';

-- ELSE

-- UPDATE tbCenter
-- SET
-- Name=pName,
-- Address=pAddress,
-- Phone=pPhone,
-- Email=pEmail,
-- InchargeName=pInchargeName,
-- Timings=pTimings
-- WHERE CenterID=pCenterID;
-- END IF;
-- END $$
-- DELIMITER ;
-- CALL prcUpdateCenter(1,'Civil Hospital','Delhi','9999999999','civilhospital@gmail.com','Dr. Amit','8 AM - 6 PM');

-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteCenter(
-- IN pCenterID INT
-- )
-- BEGIN

-- DELETE FROM tbCenter
-- WHERE CenterID=pCenterID;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertMedicine(
-- IN pCompanyName VARCHAR(100),
-- IN pMedicineName VARCHAR(100),
-- IN pDOI DATE,
-- IN pDOE DATE,
-- IN pQuantity INT
-- )
-- BEGIN
-- IF TRIM(pCompanyName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Company Name cannot be empty';

-- ELSEIF TRIM(pMedicineName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Medicine Name cannot be empty';

-- ELSEIF pQuantity<=0 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Quantity must be greater than zero';

-- ELSEIF pDOE<=pDOI THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Expiry Date must be greater than Issue Date';

-- ELSE

-- INSERT INTO tbMedicine
-- (CompanyName,MedicineName,DOI,DOE,Quantity)
-- VALUES
-- (pCompanyName,pMedicineName,pDOI,pDOE,pQuantity);
-- END IF;
-- END $$
-- DELIMITER ;
-- CALL prcInsertMedicine('Sun Pharma','Paracetamol','2024-01-01','2026-01-01',500);

-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateMedicine(
-- IN pMedicineID INT,
-- IN pCompanyName VARCHAR(100),
-- IN pMedicineName VARCHAR(100),
-- IN pDOI DATE,
-- IN pDOE DATE,
-- IN pQuantity INT
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbMedicine
-- WHERE MedicineID=pMedicineID
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Medicine ID not found';

-- ELSEIF TRIM(pCompanyName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Company Name cannot be empty';

-- ELSEIF TRIM(pMedicineName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Medicine Name cannot be empty';

-- ELSEIF pQuantity<=0 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Quantity must be greater than zero';

-- ELSEIF pDOE<=pDOI THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Expiry Date must be greater than Issue Date';

-- ELSE

-- UPDATE tbMedicine
-- SET
-- CompanyName=pCompanyName,
-- MedicineName=pMedicineName,
-- DOI=pDOI,
-- DOE=pDOE,
-- Quantity=pQuantity
-- WHERE MedicineID=pMedicineID;
-- END IF;
-- END $$
-- DELIMITER ;
-- CALL prcUpdateMedicine(1,'Cipla','Paracetamol 650','2024-02-01','2026-02-01',800);

-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteMedicine(
-- IN pMedicineID INT
-- )
-- BEGIN

-- DELETE FROM tbMedicine
-- WHERE MedicineID=pMedicineID;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertCitizen(
-- IN pName VARCHAR(100),
-- IN pFname VARCHAR(100),
-- IN pAddress VARCHAR(200),
-- IN pPhone VARCHAR(15),
-- IN pEmail VARCHAR(100),
-- IN pAadhar VARCHAR(12),
-- IN pDOR DATE
-- )
-- BEGIN

-- IF TRIM(pName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Citizen Name cannot be empty';

-- ELSEIF LENGTH(pPhone)<>10 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Phone Number must be 10 digits';

-- ELSEIF LENGTH(pAadhar)<>12 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Aadhar Number must be 12 digits';

-- ELSEIF pEmail NOT LIKE '%@%.%' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Email Address';

-- ELSEIF EXISTS(
-- SELECT * FROM tbCitizen
-- WHERE Aadhar=pAadhar
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Aadhar Number already exists';

-- ELSE

-- INSERT INTO tbCitizen
-- (Name,Fname,Address,Phone,Email,Aadhar,DOR)
-- VALUES
-- (pName,pFname,pAddress,pPhone,pEmail,pAadhar,pDOR);
-- END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateCitizen(
-- IN pCitizenID INT,
-- IN pName VARCHAR(100),
-- IN pFname VARCHAR(100),
-- IN pAddress VARCHAR(200),
-- IN pPhone VARCHAR(15),
-- IN pEmail VARCHAR(100),
-- IN pAadhar VARCHAR(12),
-- IN pDOR DATE
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbCitizen
-- WHERE CitizenID=pCitizenID
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Citizen ID not found';

-- ELSEIF TRIM(pName)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Citizen Name cannot be empty';

-- ELSEIF LENGTH(pPhone)<>10 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Phone Number must be 10 digits';

-- ELSEIF LENGTH(pAadhar)<>12 THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Aadhar Number must be 12 digits';

-- ELSEIF pEmail NOT LIKE '%@%.%' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Email Address';

-- ELSE

-- UPDATE tbCitizen
-- SET
-- Name=pName,
-- Fname=pFname,
-- Address=pAddress,
-- Phone=pPhone,
-- Email=pEmail,
-- Aadhar=pAadhar,
-- DOR=pDOR
-- WHERE CitizenID=pCitizenID;

-- END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteCitizen(
-- IN pCitizenID INT
-- )
-- BEGIN

-- DELETE FROM tbCitizen
-- WHERE CitizenID=pCitizenID;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertDosage(
-- IN pCenterID INT,
-- IN pCitizenID INT,
-- IN pMedicineID INT,
-- IN pDOVOne DATE,
-- IN pTimeOne TIME,
-- IN pNextDate DATE,
-- IN pDOVTwo DATE,
-- IN pTimeTwo TIME
-- )
-- BEGIN

-- INSERT INTO tbDosage
-- (CenterID,CitizenID,MedicineID,DOVOne,TimeOne,NextDate,DOVTwo,TimeTwo)
-- VALUES
-- (pCenterID,pCitizenID,pMedicineID,pDOVOne,pTimeOne,pNextDate,pDOVTwo,pTimeTwo);
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateDosage(
-- IN pDosageID INT,
-- IN pCenterID INT,
-- IN pCitizenID INT,
-- IN pMedicineID INT,
-- IN pDOVOne DATE,
-- IN pTimeOne TIME,
-- IN pNextDate DATE,
-- IN pDOVTwo DATE,
-- IN pTimeTwo TIME
-- )
-- BEGIN

-- UPDATE tbDosage
-- SET
-- CenterID=pCenterID,
-- CitizenID=pCitizenID,
-- MedicineID=pMedicineID,
-- DOVOne=pDOVOne,
-- TimeOne=pTimeOne,
-- NextDate=pNextDate,
-- DOVTwo=pDOVTwo,
-- TimeTwo=pTimeTwo
-- WHERE DosageID=pDosageID;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteDosage(
-- IN pDosageID INT
-- )
-- BEGIN
-- DELETE FROM tbDosage
-- WHERE DosageID=pDosageID;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertCertificate(
-- IN pDosageID INT,
-- IN pIssueDate DATE,
-- IN pCertiNo VARCHAR(50),
-- IN pStatus VARCHAR(30)
-- )
-- BEGIN

-- IF TRIM(pCertiNo)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Certificate Number cannot be empty';

-- ELSEIF pStatus NOT IN ('Issued','Pending','Verified') THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Status';

-- ELSE

-- INSERT INTO tbCertificate
-- (DosageID,IssueDate,CertiNo,Status)
-- VALUES
-- (pDosageID,pIssueDate,pCertiNo,pStatus);
-- END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateCertificate(
-- IN pCertificateID INT,
-- IN pDosageID INT,
-- IN pIssueDate DATE,
-- IN pCertiNo VARCHAR(50),
-- IN pStatus VARCHAR(30)
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbCertificate
-- WHERE CertificateID=pCertificateID
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Certificate ID not found';

-- ELSEIF TRIM(pCertiNo)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Certificate Number cannot be empty';

-- ELSEIF pStatus NOT IN ('Issued','Pending','Verified') THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Status';

-- ELSE

-- UPDATE tbCertificate
-- SET
-- DosageID=pDosageID,
-- IssueDate=pIssueDate,
-- CertiNo=pCertiNo,
-- Status=pStatus
-- WHERE CertificateID=pCertificateID;
-- END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteCertificate(
-- IN pCertificateID INT
-- )
-- BEGIN

-- DELETE FROM tbCertificate
-- WHERE CertificateID=pCertificateID;
-- END $$
-- DELIMITER ;


-- DELIMITER $$
-- CREATE PROCEDURE prcInsertFeedback(
-- IN pCitizenID INT,
-- IN pDOF DATE,
-- IN pRemarks VARCHAR(255),
-- IN pActionDetails VARCHAR(255),
-- IN pStatus VARCHAR(30)
-- )
-- BEGIN

-- IF TRIM(pRemarks)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Remarks cannot be empty';

-- ELSEIF pStatus NOT IN ('Pending','Resolved','Closed') THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Status';

-- ELSE

-- INSERT INTO tbFeedback
-- (CitizenID,DOF,Remarks,ActionDetails,Status)
-- VALUES
-- (pCitizenID,pDOF,pRemarks,pActionDetails,pStatus);
-- END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcUpdateFeedback(
-- IN pFeedbackID INT,
-- IN pCitizenID INT,
-- IN pDOF DATE,
-- IN pRemarks VARCHAR(255),
-- IN pActionDetails VARCHAR(255),
-- IN pStatus VARCHAR(30)
-- )
-- BEGIN

-- IF NOT EXISTS(
-- SELECT * FROM tbFeedback
-- WHERE FeedbackID=pFeedbackID
-- ) THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Feedback ID not found';

-- ELSEIF TRIM(pRemarks)='' THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Remarks cannot be empty';

-- ELSEIF pStatus NOT IN ('Pending','Resolved','Closed') THEN
-- SIGNAL SQLSTATE '45000'
-- SET MESSAGE_TEXT='Invalid Status';

-- ELSE

-- UPDATE tbFeedback
-- SET
-- CitizenID=pCitizenID,
-- DOF=pDOF,
-- Remarks=pRemarks,
-- ActionDetails=pActionDetails,
-- Status=pStatus
-- WHERE FeedbackID=pFeedbackID;
-- END IF;
-- END $$
-- DELIMITER ;

-- DELIMITER $$
-- CREATE PROCEDURE prcDeleteFeedback(
-- IN pFeedbackID INT
-- )
-- BEGIN
-- DELETE FROM tbFeedback
-- WHERE FeedbackID=pFeedbackID;
-- END $$
-- DELIMITER ;

-- USE VaccinationDB;
-- ALTER TABLE tbDosage MODIFY COLUMN TimeOne VARCHAR(30);

-- ALTER TABLE tbDosage MODIFY COLUMN TimeTwo VARCHAR(30);

-- SELECT * FROM tbDosage WHERE CitizenID = 11;

-- SHOW CREATE PROCEDURE prcInsertCertificate;