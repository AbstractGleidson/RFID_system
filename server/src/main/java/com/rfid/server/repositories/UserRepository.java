package com.rfid.server.repositories;

import com.rfid.server.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer> {

    // Busca um user por cpf
    public Optional<UserModel> findByCpf(String cpf);

    // Busca um user pela tag_uid
    public Optional<UserModel> findByTagUid(String tag_uid);
}
