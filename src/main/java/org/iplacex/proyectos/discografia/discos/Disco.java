package org.iplacex.proyectos.discografia.discos;

import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Modelo asociado a la coleccion discos
@Document("discos")
public class Disco {

    // Identificador del disco
    @Id
    public String _id;

    // Identificador del artista asociado
    public String idArtista;

    // Datos del disco
    public String nombre;
    public int anioLanzamiento;
    public List<String> canciones;
}