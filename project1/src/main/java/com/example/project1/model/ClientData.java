package com.example.project1.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@Table(name = "clients")
public class ClientData {
    
    @Id
    @Column(name = "clientId")
    private String clientId;

    @Column(name = "clientFname")
    private String clientFname;

    @Column(name = "clientLname")
    private String clientLname;

    @Column(name = "age")
    private int age;

    @Column(name = "address")
    private String address;

    @Column(name = "phoneNo")
    private long phoneNo;

    @Column(name = "appDate")
    private String appDate;

    @Column(name = "appTime")
    private String appTime;

    @Column(name = "diagnosis")
    private String diagnosis;
}
