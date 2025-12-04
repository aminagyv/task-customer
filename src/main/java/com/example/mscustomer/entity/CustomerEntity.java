package com.example.mscustomer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;


    @Column(name = "name")
    private String name;


    @Column(name = "email")
    private String email;


    @Column(name="password")
    private  String password;


    @Column(name = "phone_number")
    private String phoneNumber;


    @Column(name="status")
    private String status;


    @Column(name = "created_at")
    private LocalDateTime createdAt;


    @Column(name = "updateAt")
    private LocalDateTime updatedAt;
}
