package com.anhembi.coa.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    @JsonProperty("id")
    private Integer id;

    @Column(unique = true, length = 200, nullable = false)
    @JsonProperty("username")
    private String username;

    @Lob
    @JsonProperty("fullname")
    private String fullname;

    @Column(nullable = false, columnDefinition = "varchar(20) not null default 'PENDING'")
    @Enumerated(EnumType.STRING)
    @JsonProperty("status")
    private UserStatusEnum status;

    @Column(nullable = false, columnDefinition = "varchar(20) not null default 'PENDING'")
    @Enumerated(EnumType.STRING)
    @JsonProperty("access")
    private UserAccessEnum access;

    @CreationTimestamp
    @Column(updatable = false, name = "created_at")
    @JsonProperty("createdAt")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @JsonProperty("updateAt")
    private Date updatedAt;

    public void setUsername(String username){
        this.username = username;
    }

    public void setFullname(String fullname){
        this.fullname = fullname;
    }

    public void setAccess(String access){
        if (access.toUpperCase().equals("ADMINISTRADOR")) {
            this.access = this.access.ADMINISTRADOR;

        }
        else if (access.toUpperCase().equals("GERENTE")) {
            this.access = this.access.GERENTE;
        }
        else if (access.toUpperCase().equals("COLABORADOR")) {
            this.access = this.access.COLABORADOR;
        }
//        else {
//            throw new RuntimeException("Set the access level");
//        }
    }
    public void setStatus(String status){
        if (status.toUpperCase().equals("ATIVO")) {
            this.status = this.status.ATIVO;

        }
        else if (status.toUpperCase().equals("INATIVO")) {
            this.status = this.status.INATIVO;
        }
//        else {
//            throw new RuntimeException("Set user status");
//        }
    }



}
