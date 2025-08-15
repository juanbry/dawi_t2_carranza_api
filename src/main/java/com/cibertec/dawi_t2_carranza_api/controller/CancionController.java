package com.cibertec.dawi_t2_carranza_api.controller;

import com.cibertec.dawi_t2_carranza_api.model.Cancion;
import com.cibertec.dawi_t2_carranza_api.service.CancionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {

    @Autowired
    private CancionService cancionService;

    @GetMapping
    public List<Cancion> listarCanciones() {
        return cancionService.listarTodas();
    }

    @GetMapping("/{id}")
    public Optional<Cancion> obtenerCancion(@PathVariable Integer id) {
        return cancionService.obtenerPorId(id);
    }

    @PostMapping
    public String crearCancion(@RequestBody Cancion cancion) {
        try {
            cancionService.guardar(cancion);
            return "Canción registrada";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @DeleteMapping("/{id}")
    public String eliminarCancion(@PathVariable Integer id) {
        return cancionService.eliminar(id) ? "Canción eliminada" : "Canción no encontrada";
    }
}
