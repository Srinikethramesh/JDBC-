CREATE SEQUENCE employee_seq
    START WITH 1
    INCREMENT BY 1
    NOCACHE
    NOCYCLE;

CREATE TABLE employee (
    id         NUMBER(19)    DEFAULT employee_seq.NEXTVAL PRIMARY KEY,
    name       VARCHAR2(100) NOT NULL,
    email      VARCHAR2(150) NOT NULL UNIQUE,
    department VARCHAR2(100) NOT NULL,
    salary     NUMBER(15,2)  NOT NULL
);
