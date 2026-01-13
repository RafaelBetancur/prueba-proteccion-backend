package com.example.TicketSistem.controller;

import com.example.TicketSistem.domain.TipoTicket;

public record TicketRequest(
        TipoTicket tipo,
        Integer prioridadManual,
        Long usuarioId,
        String descripcion
) {}
