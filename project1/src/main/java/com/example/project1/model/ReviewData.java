package com.example.project1.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@Table(name = "reviews")
public class ReviewData {
    
    @Id
    @Column(name = "clientId")
    private String clientId;

    @Column(name = "clientFname")
    private String clientFname;

    @Column(name = "review")
    private String review;

    @Temporal(TemporalType.DATE)
    private Date revDate;
}
