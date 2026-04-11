-- CUSTOMER TABLE
CREATE TABLE CUSTOMER (
                          CUSTOMER_NUMBER INT PRIMARY KEY,
                          CUSTOMER_NAME VARCHAR(50) NOT NULL,
                          CUSTOMER_MOBILE VARCHAR(20) NOT NULL,
                          CUSTOMER_EMAIL VARCHAR(50) NOT NULL,
                          ADDRESS1 VARCHAR(100) NOT NULL,
                          ADDRESS2 VARCHAR(100),
                          ACCOUNT_TYPE VARCHAR(20) NOT NULL
);

-- ACCOUNT TABLE
CREATE TABLE ACCOUNT (
                         ACCOUNT_NUMBER INT PRIMARY KEY,
                         ACCOUNT_TYPE VARCHAR(20) NOT NULL,
                         AVAILABLE_BALANCE DECIMAL(15,2) NOT NULL,
                         CUSTOMER_NUMBER INT NOT NULL,

                         CONSTRAINT FK_CUSTOMER_ACCOUNT
                             FOREIGN KEY (CUSTOMER_NUMBER)
                                 REFERENCES CUSTOMER (CUSTOMER_NUMBER)
);