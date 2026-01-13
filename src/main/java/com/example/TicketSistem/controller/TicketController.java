package com.example.TicketSistem.controller;

import com.example.TicketSistem.domain.Ticket;
import com.example.TicketSistem.domain.Usuario;
import com.example.TicketSistem.service.TicketService;
import com.example.TicketSistem.service.TicketServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "*")
public class TicketController {

    private final TicketService ticketService;
    private final TicketServiceImpl ticketServiceImpl;

    public TicketController(TicketService ticketService, TicketServiceImpl ticketServiceImpl) {
        this.ticketService = ticketService;
        this.ticketServiceImpl = ticketServiceImpl;
    }

    @PostMapping
    public Ticket crearTicket(@RequestBody TicketRequest request) {
        Usuario usuario = ticketServiceImpl.obtenerUsuario(request.usuarioId());

        Ticket ticket = new Ticket();
        ticket.setTipo(request.tipo());
        ticket.setPrioridadManual(request.prioridadManual());
        ticket.setUsuario(usuario);
        ticket.setDescripcion(request.descripcion());

        return ticketService.crearTicket(ticket);
    }

    @GetMapping("/ordenados")
    public List<Ticket> obtenerOrdenados() {
        return ticketService.obtenerTicketsOrdenados();
    }
}
