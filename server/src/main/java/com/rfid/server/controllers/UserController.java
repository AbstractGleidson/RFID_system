package com.rfid.server.controllers; // 1. Boa Prática: Package correto

import com.rfid.server.models.UserModel;
import com.rfid.server.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus; // 2. Boa Prática: Usar HttpStatus enum
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/user/hello")
    public String helloWorld(){
        return "Olá user!";
    }

    // Endpoint: Buscar usuário por CPF
    // Caminho completo: GET /user/{cpf}
    @GetMapping("/user/{cpf}")
    public ResponseEntity<UserModel> searchUser(@PathVariable String cpf){

        Optional<UserModel> userOptional = userRepository.findByCpf(cpf);

        if(userOptional.isEmpty()){
            // Retorna 404 Not Found sem corpo
            return ResponseEntity.notFound().build();
        }

        // Retorna 200 OK com o usuário encontrado
        return ResponseEntity.ok(userOptional.get());
    }

    // Endpoint: Cadastrar novo usuário
    // Caminho completo: POST /user
    @PostMapping("/user")
    public ResponseEntity<UserModel> registerUser(@RequestBody UserModel user)
    {
        UserModel savedUser = userRepository.save(user);

        // Retornar 201 Created para POST com sucesso
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }
}