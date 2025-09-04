package com.rodiugurlu.newbackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.util.Date;

@Data
@MappedSuperclass
public class BaseEntity {
    public static final String SEQUENCE = "SEQ_GENERATOR";
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BaseEntity.SEQUENCE)
    private int id;

    @CreatedDate
    @Column(name = "ROWCREATETIME", updatable = false)
    private Date rowCreateTime;

    @LastModifiedDate
    @Column(name = "ROWUPDATETIME")
    private Date rowUpdateTime;

    @Column(name = "ROWCREATEDBY")
    private String rowCreatedBy;

    @Column(name = "ROWUPDATEDBY")
    private String rowUpdatedBy;

    @PrePersist
    protected void onCreate() {
        rowCreateTime = new Date();
        rowUpdateTime = rowCreateTime;
    }

    @PreUpdate
    protected void onUpdate() {
        rowUpdateTime = new Date();
    }

}
