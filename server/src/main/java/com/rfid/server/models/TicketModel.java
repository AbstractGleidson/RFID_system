package com.rfid.server.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ticket")
public class TicketModel {

    // id da passagem
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ticket")
    private Long ticketID;

    // data de uso da passagem
    @Column(name = "date_user", nullable = false)
    private LocalDateTime dateUser;

    // usuário relacionado a passagem
    @ManyToOne(fetch = FetchType.LAZY) // define uma relação muitos pra um
    @JoinColumn(name = "id_user", nullable = false)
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

    public Long getTicketID() {
        return ticketID;
    }

    // cria a data de uso da passagem de acordo com a data atual
    public void onCreateDateUser() {
        this.dateUser = LocalDateTime.now();
    }

    public void setTicketID(Long ticketID) {
        this.ticketID = ticketID;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }
}
