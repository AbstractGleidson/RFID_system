package com.rfid.server.resquests;

public record UserBodyRequest (String name, String cpf, String uid, int tickets) {}
