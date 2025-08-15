package com.cibertec.dawi_t2_carranza_api.service;

import com.cibertec.dawi_t2_carranza_api.model.Artista;
import com.cibertec.dawi_t2_carranza_api.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository artistaRepository;

    public List<Artista> listarTodos() {
        return artistaRepository.findAll();
    }

    public Optional<Artista> obtenerPorId(Integer id) {
        return artistaRepository.findById(id);
    }

    public Artista guardar(Artista artista) {
        return artistaRepository.save(artista);
    }

    public Optional<Artista> actualizar(Integer id, Artista artistaActualizado) {
        return artistaRepository.findById(id).map(artistaExistente -> {
            artistaExistente.setNombreArtista(artistaActualizado.getNombreArtista());
            artistaExistente.setPaisOrigen(artistaActualizado.getPaisOrigen());
            artistaExistente.setGeneroMusical(artistaActualizado.getGeneroMusical());
            artistaExistente.setFechaDebut(artistaActualizado.getFechaDebut());
            return artistaRepository.save(artistaExistente);
        });
    }

    public boolean eliminar(Integer id) {
        if (artistaRepository.existsById(id)) {
            artistaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}