package com.rfid.server.controllers;

import com.rfid.server.exceptions.InvalidNumberTickets;
import com.rfid.server.exceptions.UserNotFound;
import com.rfid.server.models.TicketModel;
import com.rfid.server.models.UserModel;
import com.rfid.server.repositories.TicketRepository;
import com.rfid.server.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private TicketRepository ticketRepository;

    // Endpoint: Cadastra o uso de um ticket
    // Caminho completo: GET /tickets/user/{tag_uid}
    @GetMapping("/user/{tag_uid}")
    public ResponseEntity<?> registerUserTicket(@RequestAttribute String tag_uid) throws UserNotFound, InvalidNumberTickets {

        try{
            TicketModel ticket = ticketService.userTicket(tag_uid);
            return ResponseEntity.ok().body(ticket);
        }
        catch (UserNotFound e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (InvalidNumberTickets e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Endpoint: Adiciona tickets para um usuário pelo uid
    // Caminho completo: GET /tickets/add/{tag_id}
    @GetMapping("/add/{tag_uid}")
    public ResponseEntity<?> addTicketUid(@RequestAttribute String tag_uid, @RequestBody Map<String, Integer> tickets) throws UserNotFound, InvalidNumberTickets {

        try{
            UserModel user = ticketService.addTicketByTagUid(tag_uid, tickets.get("quantity"));
            return ResponseEntity.ok().body(user);
        }
        catch (UserNotFound e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (InvalidNumberTickets e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Endpoint: Adiciona tickets para um usuário pelo cpf
    // Caminho completo: GET /tickets/add/{cpf}
    @GetMapping("/add/{cpf}")
    public ResponseEntity<?> addTicketCpf(@RequestAttribute String cpf, @RequestBody Map<String, Integer> tickets) throws UserNotFound, InvalidNumberTickets {

        try{
            UserModel user = ticketService.addTicketByTagUid(cpf, tickets.get("quantity"));
            return ResponseEntity.ok().body(user);
        }
        catch (UserNotFound e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (InvalidNumberTickets e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Endpoint: Adiciona tickets para um usuário pelo cpf
    // Caminho completo: GET /tickets/add/{cpf}
    @GetMapping("cpf/{cpf}")
    public ResponseEntity<List<TicketModel>> searchTicketByCpf(@RequestAttribute String cpf) throws UserNotFound, InvalidNumberTickets {

        return ResponseEntity.ok().body(ticketRepository.findByUserCpf(cpf));
    }

    // Endpoint: Adiciona tickets para um usuário pelo cpf
    // Caminho completo: GET /tickets/add/{cpf}
    @GetMapping("tag/{uid}")
    public ResponseEntity<List<TicketModel>> searchTicketByUid(@RequestAttribute String uid) throws UserNotFound, InvalidNumberTickets {

        return ResponseEntity.ok().body(ticketRepository.findByUserCpf(uid));
    }

    // Endpoint: Busca histórico de tickets de um usuário pelo CPF num intervalo de tempo.
    //Caminho completo: GET /tickets/cpf/{cpf}?inicio={dataIso}&fim={dataIso}
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<List<TicketModel>> searchTicketByCpfBetween(
            @PathVariable String cpf,
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime init,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        List<TicketModel> tickets = ticketRepository.findByUserCpfAndDateUserBetween(cpf, init, end);
        return ResponseEntity.ok().body(tickets);
    }

    // Endpoint: Busca histórico de tickets de um usuário pelo UID da Tag num intervalo de tempo.
    // Caminho completo: GET /tickets/tag/{uid}?inicio={dataIso}&fim={dataIso}
    @GetMapping("/tag/{uid}")
    public ResponseEntity<List<TicketModel>> searchTicketByUidBetween(
            @PathVariable String uid,
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime init,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<TicketModel> tickets = ticketRepository.findByUserTagUidAndDateUserBetween(uid, init, end);

        return ResponseEntity.ok().body(tickets);
    }
}
