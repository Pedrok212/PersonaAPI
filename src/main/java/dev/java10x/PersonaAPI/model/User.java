package dev.java10x.PersonaAPI.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_table")

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nameUser;
    private Integer idadeUser;
    private String passwordUser;

    // Construtor obrigatório para o JPA
    public User() {
    }


    public User(Long id, String nameUser, Integer idadeUser, String passwordUser) {
        this.id = id;
        this.nameUser = nameUser;
        this.idadeUser = idadeUser;
        this.passwordUser = passwordUser;
    }



    public Long getId() {
        return id;
    }

    public String getNameUser() {
        return nameUser;
    }

    public Integer getIdadeUser() {
        return idadeUser;
    }

    public String getPasswordUser() {
        return passwordUser;
    }
}
