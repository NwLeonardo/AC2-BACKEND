package com.mycompany.apirest.repository;

import com.mycompany.apirest.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Integer> {
    
    List<Evento> findByStatus(String status);
    
    List<Evento> findByCategoria(String categoria);
    
    List<Evento> findByOrganizador(String organizador);
    
    List<Evento> findByStatusOrderByDataEventoAsc(String status);
}