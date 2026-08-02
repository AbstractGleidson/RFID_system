package com.rfid.server.controllers;

import com.rfid.server.exceptions.InvalidNumberTickets;
import com.rfid.server.exceptions.UserNotFound;
import com.rfid.server.models.TicketModel;
import com.rfid.server.models.UserModel;
import com.rfid.server.repositories.TicketRepository;
import com.rfid.server.repositories.UserRepository;
import com.rfid.server.resquests.AddTicketUidRequest;
import com.rfid.server.resquests.UserBodyReturnRequest;
import com.rfid.server.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Controle do fluxo de atividade dos tickets
@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    // Endpoint: Cadastra o uso de um ticket
    // Caminho completo: GET /tickets/use/{tag_uid}
    @CrossOrigin
    @GetMapping("/use/{tag_uid}")
    public ResponseEntity<?> registerUserTicket(@PathVariable String tag_uid) throws UserNotFound, InvalidNumberTickets {
        try{
            TicketModel ticket = ticketService.userTicket(tag_uid);
            Optional<UserModel> userOptional = userRepository.findByTagUid(tag_uid);

            if(userOptional.isEmpty())
                throw new UserNotFound("Usuário não encontrado!");

            UserModel user = userOptional.get();

            UserBodyReturnRequest returnRequest = new UserBodyReturnRequest(
                    user.getName(),
                    user.getCpf(),
                    user.getTagUid(),
                    user.getTickets(),
                    ticket.getTicketID(),
                    ticket.getDateUser()
            );

            return ResponseEntity.ok().body(returnRequest);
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
    // Caminho completo: GET /tickets/add
    @PostMapping("/tag/add")
    public ResponseEntity<?> addTicketUid(@RequestBody AddTicketUidRequest requestBody) throws UserNotFound, InvalidNumberTickets {

        try{
            UserModel user = ticketService.addTicketByTagUid(requestBody.uid(), requestBody.tickets());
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

    // Endpoint: Busca a lista de tickets de um usuário pelo cpf
    // Caminho completo: GET /tickets/cpf/{cpf}
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<List<TicketModel>> searchTicketByCpf(@PathVariable String cpf) throws UserNotFound, InvalidNumberTickets {
        return ResponseEntity.ok().body(ticketRepository.findByUserCpf(cpf));
    }

    // Endpoint: Busca a lista de tickets de um usuário pelo uid
    // Caminho completo: GET /tickets/tag/{uid}
    @GetMapping("/tag/{uid}")
    public ResponseEntity<List<TicketModel>> searchTicketByUid(@PathVariable String uid) throws UserNotFound, InvalidNumberTickets {
        return ResponseEntity.ok().body(ticketRepository.findByUserTagUid(uid));
    }

    // Endpoint: Busca histórico de tickets de um usuário pelo cpf num intervalo de tempo.
    //Caminho completo: GET /tickets/cpf/{cpf}
    @GetMapping("/interval/cpf/{cpf}")
    public ResponseEntity<List<TicketModel>> searchTicketByCpfBetween(
            @PathVariable String cpf,
            @RequestParam("init") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime init,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        List<TicketModel> tickets = ticketRepository.findByUserCpfAndDateUserBetween(cpf, init, end);
        return ResponseEntity.ok().body(tickets);
    }

    // Endpoint: Busca histórico de tickets de um usuário pelo uid num intervalo de tempo.
    // Caminho completo: GET /tickets/tag/{uid}
    @GetMapping("/interval/tag/{uid}")
    public ResponseEntity<List<TicketModel>> searchTicketByUidBetween(
            @PathVariable String uid,
            @RequestParam("init") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime init,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<TicketModel> tickets = ticketRepository.findByUserTagUidAndDateUserBetween(uid, init, end);

        return ResponseEntity.ok().body(tickets);
    }
}
