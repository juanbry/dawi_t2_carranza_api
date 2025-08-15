package com.cibertec.dawi_t2_carranza_api.repository;

import com.cibertec.dawi_t2_carranza_api.model.Artista;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ArtistaRepository extends JpaRepository<Artista, Integer> {

    // Artista con más canciones
    @Query("SELECT a FROM Artista a ORDER BY size(a.canciones) DESC")
    List<Artista> findArtistasMasCanciones(Pageable pageable);

    // Top artistas por reproducciones
    @Query("SELECT a, SUM(c.numeroReproducciones) as total FROM Artista a JOIN a.canciones c GROUP BY a ORDER BY total DESC")
    List<Object[]> findTopArtistasPorReproducciones(Pageable pageable);
}
