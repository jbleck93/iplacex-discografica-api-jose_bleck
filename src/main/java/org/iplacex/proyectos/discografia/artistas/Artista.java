package org.iplacex.proyectos.discografia.artistas;

import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Modelo asociado a la coleccion artistas
@Document("artistas")
public class Artista {

    // Identificador del artista
    @Id
    public String _id;

    // Datos del artista
    public String nombre;
    public List<String> estilos;
    public int anioFundacion;
    public boolean estaActivo;
}