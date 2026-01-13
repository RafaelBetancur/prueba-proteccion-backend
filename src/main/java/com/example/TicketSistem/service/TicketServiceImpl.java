package com.example.TicketSistem.service;

import com.example.TicketSistem.domain.Ticket;
import com.example.TicketSistem.domain.TipoTicket;
import com.example.TicketSistem.domain.Usuario;
import com.example.TicketSistem.repository.TicketRepository;
import com.example.TicketSistem.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, UsuarioRepository usuarioRepository) {
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Ticket crearTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> obtenerTicketsOrdenados() {
        List<Ticket> tickets = ticketRepository.findAll();

        return tickets.stream()
                .sorted(Comparator
                        .comparing((Ticket t) -> ordenTipo(t.getTipo()))
                        .thenComparing(Ticket::getPrioridadManual).reversed()
                        .thenComparing(Ticket::getFechaCreacion))
                .toList();
    }

    private int ordenTipo(TipoTicket tipo) {
        return switch (tipo) {
            case INCIDENTE -> 1;
            case REQUERIMIENTO -> 2;
            case CONSULTA -> 3;
        };
    }

    public Usuario obtenerUsuario(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}
