package com.jtc.ClientPackages;


import jakarta.persistence.*;

@Entity
@Table(name = "contact_persons")

public class ContactPerson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String designation;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}

