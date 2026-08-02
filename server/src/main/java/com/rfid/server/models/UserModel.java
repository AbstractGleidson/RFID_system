package com.rfid.server.models;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class UserModel{

    // id do usuário gerado de forma automatica
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private int userID;

    // nome do usuário
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    // cpf do usuário
    @Column(name = "cpf", nullable = false, length = 15, unique = true)
    private String cpf;

    // tag uid do usuário
    @Column(name = "tag_uid", nullable = false, length = 50, unique = true)
    private String tagUid;

    // quantidade de passagens que do usuário
    @Column(name = "tickets", nullable = false)
    private int tickets;

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public int getTickets() {
        return tickets;
    }

    public int getUserID() {
        return userID;
    }

    public String getTagUid() {
        return tagUid;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setTickets(int tickets) {
        this.tickets = tickets;
    }

    public void setTagUid(String tagUid) {
        this.tagUid = tagUid;
    }
}
