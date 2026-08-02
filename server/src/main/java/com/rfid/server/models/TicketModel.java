package com.rfid.server.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ticket")
public class TicketModel {

    // id da passagem
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ticket")
    private int ticketID;

    // data de uso da passagem
    @Column(name = "date_user", nullable = false)
    private LocalDateTime dateUser;

    // usuário relacionado a passagem
    @ManyToOne(fetch = FetchType.LAZY) // define uma relação muitos pra um
    @JoinColumn(name = "id_user", nullable = false)
    @JsonIgnore
    private UserModel user;

    // construtor que inicializa a data
    public TicketModel(){
        onCreateDateUser();
    }

    public UserModel getUser() {
        return user;
    }

    public LocalDateTime getDateUser() {
        return dateUser;
    }

    public int getTicketID() {
        return ticketID;
    }

    // cria a data de uso da passagem de acordo com a data atual
    public void onCreateDateUser() {
        this.dateUser = LocalDateTime.now();
    }

    public void setTicketID(int ticketID) {
        this.ticketID = ticketID;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }
}
