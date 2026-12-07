package com.visiotech.minibancogradle.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.math.BigDecimal;


@Entity
@Table(name = "cuenta")
public class CuentaJpaEntity {

    @Id
    @Column(name = "id", nullable = false, length = 36)
    private String id;

    @Column(name = "titular", nullable = false, length=100)
    private String titular;

    @Column(name="saldo", nullable = false, precision = 19, scale = 2)
    private BigDecimal saldo;

    @Column(name="version", nullable = false)
    private Long version;

    public CuentaJpaEntity(){
        //constructor que exige jpa
    }


    public CuentaJpaEntity(String id, String titular, BigDecimal saldo){
        this.id=id;
        this.titular=titular;
        this.saldo=saldo;
    }

    public String getId() { return id; }
    public String getTitular() { return titular; }
    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }
    public Long getVersion() { return version; }



}
