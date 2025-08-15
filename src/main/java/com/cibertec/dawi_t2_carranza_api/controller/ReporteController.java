package com.cibertec.dawi_t2_carranza_api.controller;

import com.cibertec.dawi_t2_carranza_api.model.Cancion;
import com.cibertec.dawi_t2_carranza_api.model.Artista;
import com.cibertec.dawi_t2_carranza_api.repository.CancionRepository;
import com.cibertec.dawi_t2_carranza_api.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import java.util.*;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    @Autowired
    private CancionRepository cancionRepo;

    @Autowired
    private ArtistaRepository artistaRepo;

    // Parte A
    @GetMapping("/genero/{genero}")
    public List<Cancion> cancionesPorGenero(@PathVariable String genero) {
        return cancionRepo.findByGeneroArtista(genero);
    }

    // Parte B
@GetMapping("/estadisticas")
public Map<String, Object> estadisticas() {
    Map<String, Object> datos = new HashMap<>();
    datos.put("cancionMasReproducida", 
        cancionRepo.findCancionesMasReproducidas(Pageable.ofSize(1)).get(0)
    );
    datos.put("artistaConMasCanciones", 
        artistaRepo.findArtistasMasCanciones(Pageable.ofSize(1)).get(0)
    );
    datos.put("promedioDuracionPorGenero", cancionRepo.promedioDuracionPorGenero());
    datos.put("totalReproduccionesPorPais", cancionRepo.totalReproduccionesPorPais());
    return datos;
}

@GetMapping("/top-artistas/{limite}")
public List<Object[]> topArtistas(@PathVariable int limite) {
    return artistaRepo.findTopArtistasPorReproducciones(Pageable.ofSize(limite));
}

}
