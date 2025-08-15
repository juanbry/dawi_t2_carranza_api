package com.cibertec.dawi_t2_carranza_api.service;

import com.cibertec.dawi_t2_carranza_api.model.Artista;
import com.cibertec.dawi_t2_carranza_api.model.Cancion;
import com.cibertec.dawi_t2_carranza_api.repository.ArtistaRepository;
import com.cibertec.dawi_t2_carranza_api.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CancionService {

    @Autowired
    private CancionRepository cancionRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

    public List<Cancion> listarTodas() {
        return cancionRepository.findAll();
    }

    public Optional<Cancion> obtenerPorId(Integer id) {
        return cancionRepository.findById(id);
    }

    public Cancion guardar(Cancion cancion) throws Exception {
        // 1. Verificar que el artista que nos pasan en el JSON exista en la BD.
        Artista artista = artistaRepository.findById(cancion.getArtista().getIdArtista())
            .orElseThrow(() -> new Exception("Error: El artista con ID " + cancion.getArtista().getIdArtista() + " no existe."));

        // 2. Asignamos el objeto Artista completo a la canción.
        cancion.setArtista(artista);

        // 3. ¡La validación clave! Usamos el método del repositorio.
        if (cancionRepository.existsByTituloAndArtista(cancion.getTitulo(), artista)) {
            throw new Exception("Error: Ya existe una canción con el título '" + cancion.getTitulo() + "' para este artista.");
        }

        return cancionRepository.save(cancion);
    }

    public boolean eliminar(Integer id) {
        if (cancionRepository.existsById(id)) {
            cancionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}