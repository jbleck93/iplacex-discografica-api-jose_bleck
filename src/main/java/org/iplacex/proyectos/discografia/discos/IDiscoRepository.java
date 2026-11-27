package org.iplacex.proyectos.discografia.discos;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

// Repositorio para administrar los discos en MongoDB
public interface IDiscoRepository extends MongoRepository<Disco, String> {

    // Buscar todos los discos asociados a un artista
    @Query("{ 'idArtista': ?0 }")
    List<Disco> findDiscosByIdArtista(String idArtista);
}