package com.example.repository;

import com.example.model.Salle;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface SalleRepository {

    //------trouver les salles disponibles par créneau
    List<Salle> findAvailableRooms(LocalDateTime start, LocalDateTime end);

    //-------la recherche multi-critères
    List<Salle> findByCriteria(Map<String, Object> criteria);

    //-----la pagination
    List<Salle> findAllPaginated(int page, int size);

    //------compter le nombre total de salles (pour la pagination)
    long count();

    //--------CRUD de base
    Salle findById(Long id);
    List<Salle> findAll();
    void save(Salle salle);
    void update(Salle salle);
    void delete(Salle salle);
}