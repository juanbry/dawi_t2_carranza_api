package com.cibertec.dawi_t2_carranza_api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Table(name = "cancion")
@Data
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCancion; // Cambiado para seguir convención Java

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(name = "duracion_segundos")
    private int duracionSegundos;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_lanzamiento")
    private Date fechaLanzamiento;
    
    @Column(name = "numero_reproducciones")
    private int numeroReproducciones;

    @ManyToOne(fetch = FetchType.EAGER) // EAGER para traer siempre el artista con la canción
    @JoinColumn(name = "id_artista", nullable = false)
    @JsonBackReference // Clave para evitar bucles infinitos
    private Artista artista;
}