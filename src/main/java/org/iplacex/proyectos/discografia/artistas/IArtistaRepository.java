package org.iplacex.proyectos.discografia.artistas;

import org.springframework.data.mongodb.repository.MongoRepository;

// Repositorio para administrar los artistas en MongoDB
public interface IArtistaRepository extends MongoRepository<Artista, String> {

}