package com.rfid.server.repositories;

import com.rfid.server.models.TicketModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<TicketModel, Integer> {

    // encontra todas as passagens usadas por um cpf nesse intervalo de tempo
    public List<TicketModel> findByUserCpfAndDateUserBetween(String cpf, LocalDateTime init, LocalDateTime end);

    // encontra todas as passagens usadas por uma tag nesse intervalo de tempo
    public List<TicketModel> findByUserTagUidAndDateUserBetween(String tag_uid, LocalDateTime init, LocalDateTime end);

    // encontra todas as passagens de um cpf
    public List<TicketModel> findByUserCpf(String cpf);

    // encontra todas as passagen de uma tag
    public List<TicketModel> findByUserTagUid(String tag_uid);
}
