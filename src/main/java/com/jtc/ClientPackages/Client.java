package com.jtc.ClientPackages;

import com.jtc.ProjectPackages.Project;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


@Entity
@Table(name = "clients")

    public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_id", unique = true)
    private String clientId;

    @Column(name = "client_name", nullable = false)
    private String clientName;

    @Column(name = "relationship_date")
    private String clientRelationshipDate;

    // One Client -> Many Contact Persons
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<ContactPerson> contactPersons = new ArrayList<>();

    // One Client -> Many Projects
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Project> projects = new ArrayList<>();


    @PrePersist
    public void onCreate() {
        this.clientRelationshipDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

    }


}

