package com.example.TicketSistem.service;

import com.example.TicketSistem.domain.Ticket;

import java.util.List;

public interface TicketService {

    Ticket crearTicket(Ticket ticket);

    List<Ticket> obtenerTicketsOrdenados();
}
