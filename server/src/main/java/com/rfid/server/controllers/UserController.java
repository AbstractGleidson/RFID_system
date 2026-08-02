package com.rfid.server.controllers;

import com.rfid.server.models.UserModel;
import com.rfid.server.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Endpoint: Buscar usuário por cpf
    // Caminho completo: GET /user/{cpf}
    @GetMapping("/user/{cpf}")
    public ResponseEntity<UserModel> searchUser(@PathVariable String cpf){

        Optional<UserModel> userOptional = userRepository.findByCpf(cpf);

        if(userOptional.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userOptional.get());
    }

    // Endpoint: Cadastrar novo usuário
    // Caminho completo: POST /user
    @PostMapping("/user")
    public ResponseEntity<UserModel> registerUser(@RequestBody UserModel user)
    {
        UserModel savedUser = userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }
}