package com.rfid.server.services;

import com.rfid.server.exceptions.InvalidNumberTickets;
import com.rfid.server.exceptions.UserNotFound;
import com.rfid.server.models.TicketModel;
import com.rfid.server.models.UserModel;
import com.rfid.server.repositories.TicketRepository;
import com.rfid.server.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TicketService {

    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;

    public TicketService(UserRepository userRepository, TicketRepository ticketRepository) {
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
    }

    // adiciona ticket pelo cpf
    @Transactional
    public UserModel addTicketByCpf(String cpf, int tickets) throws UserNotFound, InvalidNumberTickets{
        if(tickets <= 0)
            throw  new InvalidNumberTickets("Quantidade menor ou igual a zero de tickets!");

        Optional<UserModel> user = userRepository.findByCpf(cpf);

        if(user.isEmpty())
            throw new UserNotFound("Usuário não encontrdo");

        user.get().setTickets(user.get().getTickets() + tickets); // adiciona os tickets
        userRepository.save(user.get()); // salva o novo valor no banco de dados

        return user.get();
    }


    // adiciona ticket pela tag
    @Transactional
    public UserModel addTicketByTagUid(String uid, int tickets) throws UserNotFound, InvalidNumberTickets{
        if(tickets <= 0)
            throw  new InvalidNumberTickets("Quantidade menor ou igual a zero de tickets!");

        Optional<UserModel> user = userRepository.findByTagUid(uid);

        if(user.isEmpty())
            throw new UserNotFound("Usuário não encontrdo");

        user.get().setTickets(user.get().getTickets() + tickets); // adiciona os tickets
        userRepository.save(user.get()); // salva o novo valor no banco de dados

        return user.get();
    }

    @Transactional
    public TicketModel userTicket(String uid) throws UserNotFound, InvalidNumberTickets{
        Optional<UserModel> user = userRepository.findByTagUid(uid);

        if(user.isEmpty())
            throw new UserNotFound("Usuário não encontrado!");

        if(user.get().getTickets() <= 0)
            throw new InvalidNumberTickets("Tickets não suficientes!");

        user.get().setTickets(user.get().getTickets()-1); // decrementa 1 na quantidade de tickets
        userRepository.save(user.get());

        TicketModel ticket = new TicketModel();
        ticket.setUser(user.get());
        ticketRepository.save(ticket); // salva o ticket usado

        return ticket;
    }
}
