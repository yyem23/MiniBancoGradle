CREATE TABLE cuenta(
    id VARCHAR2(36) NOT NULL,
    titular VARCHAR2(100) NOT NULL,
    saldo NUMBER(19,2) NOT NULL,
    version NUMBER(19) DEFAULT 0 NOT NULL,
    CONSTRAINT pk_cuenta PRIMARY KEY(id),
    CONSTRAINT ck_cuenta_saldo_no_negativo CHECK(saldo >=0)
);
