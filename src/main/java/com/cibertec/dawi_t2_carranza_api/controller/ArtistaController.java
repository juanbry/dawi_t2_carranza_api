package com.cibertec.dawi_t2_carranza_api.controller;

import com.cibertec.dawi_t2_carranza_api.model.Artista;
import com.cibertec.dawi_t2_carranza_api.service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    @Autowired
    private ArtistaService artistaService;

    @GetMapping
    public List<Artista> listarArtistas() {
        return artistaService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Artista> obtenerArtista(@PathVariable Integer id) {
        return artistaService.obtenerPorId(id);
    }

    @PostMapping
    public Artista crearArtista(@RequestBody Artista artista) {
        return artistaService.guardar(artista);
    }

    @PutMapping("/{id}")
    public Optional<Artista> actualizarArtista(@PathVariable Integer id, @RequestBody Artista artista) {
        return artistaService.actualizar(id, artista);
    }

    @DeleteMapping("/{id}")
    public String eliminarArtista(@PathVariable Integer id) {
        return artistaService.eliminar(id) ? "Artista eliminado" : "Artista no encontrado";
    }
}
