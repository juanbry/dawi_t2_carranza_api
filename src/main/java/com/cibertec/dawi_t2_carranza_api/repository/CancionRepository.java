package com.cibertec.dawi_t2_carranza_api.repository;

import com.cibertec.dawi_t2_carranza_api.model.Artista;
import com.cibertec.dawi_t2_carranza_api.model.Cancion;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CancionRepository extends JpaRepository<Cancion, Integer> {

    boolean existsByTituloAndArtista(String titulo, Artista artista);

    // Filtrar canciones por género del artista
    @Query("SELECT c FROM Cancion c WHERE c.artista.generoMusical = :genero")
    List<Cancion> findByGeneroArtista(String genero);

    // Canción más reproducida
    @Query("SELECT c FROM Cancion c ORDER BY c.numeroReproducciones DESC")
    List<Cancion> findCancionesMasReproducidas(Pageable pageable);

    // Promedio duración por género
    @Query("SELECT c.artista.generoMusical, AVG(c.duracionSegundos) FROM Cancion c GROUP BY c.artista.generoMusical")
    List<Object[]> promedioDuracionPorGenero();

    // Total de reproducciones por país
    @Query("SELECT c.artista.paisOrigen, SUM(c.numeroReproducciones) FROM Cancion c GROUP BY c.artista.paisOrigen")
    List<Object[]> totalReproduccionesPorPais();
}
