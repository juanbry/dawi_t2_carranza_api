package com.cibertec.dawi_t2_carranza_api.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "artista")
@Data
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idArtista; // Cambiado para seguir convención Java

    @Column(name = "nombre_artista", nullable = false, length = 100)
    private String nombreArtista;

    @Column(name = "pais_origen", length = 50)
    private String paisOrigen;

    @Column(name = "genero_musical", nullable = false, length = 50)
    private String generoMusical;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_debut")
    private Date fechaDebut;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference // Clave para evitar bucles infinitos al mostrar JSON
    private List<Cancion> canciones;
}