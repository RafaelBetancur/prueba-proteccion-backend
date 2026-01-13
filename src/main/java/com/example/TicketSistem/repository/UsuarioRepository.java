package com.example.TicketSistem.repository;

import com.example.TicketSistem.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}