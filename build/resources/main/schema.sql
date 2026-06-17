-- Oracle DDL: create sequence and table for employee
-- Run this once against your Oracle XE schema

BEGIN
   EXECUTE IMMEDIATE 'CREATE SEQUENCE employee_seq START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE';
EXCEPTION
   WHEN OTHERS THEN
      IF SQLCODE != -955 THEN RAISE; END IF; -- ORA-00955: name already used
END;
/

BEGIN
   EXECUTE IMMEDIATE '
      CREATE TABLE employee (
          id         NUMBER(19)    DEFAULT employee_seq.NEXTVAL PRIMARY KEY,
          name       VARCHAR2(100) NOT NULL,
          email      VARCHAR2(150) NOT NULL UNIQUE,
          department VARCHAR2(100) NOT NULL,
          salary     NUMBER(15,2)  NOT NULL
      )
   ';
EXCEPTION
   WHEN OTHERS THEN
      IF SQLCODE != -955 THEN RAISE; END IF; -- ORA-00955: table already exists
END;
/
