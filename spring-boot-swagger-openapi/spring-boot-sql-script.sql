USE employee_tracker;
CREATE TABLE employee(
id int NOT NULL AUTO_INCREMENT,
first_Name varchar(100) DEFAULT NULL,
last_Name varchar(100) DEFAULT NULL,
email varchar(100) DEFAULT NULL,
primary key(id)
)
ENGINE =InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1

INSERT INTO employee values(1,'leslie','andrews','leslie@gmailcom'),(2,'Emma','Baumagailen','emma@gmailcom'),(3,'Avani','Gupta','avani@gmailcom'),(4,'Yuvin','Petrov','yuvin@gmailcom'),(5,'Julli','vagu','julli@gmailcom');