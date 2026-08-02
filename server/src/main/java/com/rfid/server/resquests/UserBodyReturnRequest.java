package com.rfid.server.resquests;

import java.time.LocalDateTime;

public record UserBodyReturnRequest (String name, String cpf, String uid, int tickets, int idTicket, LocalDateTime dateUseticket){}