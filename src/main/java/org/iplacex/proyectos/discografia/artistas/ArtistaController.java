package org.iplacex.proyectos.discografia.artistas;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ArtistaController {

    private final IArtistaRepository artistaRepository;

    public ArtistaController(IArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    // Agregar un artista
    @PostMapping(value = "/artista",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleInsertArtistaRequest(
            @RequestBody Artista artista) {

        artista._id = null;
        Artista nuevoArtista = artistaRepository.insert(artista);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoArtista);
    }

    // Obtener todos los artistas
    @GetMapping(value = "/artistas",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Artista>> HandleGetAristasRequest() {

        return ResponseEntity.ok(artistaRepository.findAll());
    }

    // Buscar un artista por su ID
    @GetMapping(value = "/artista/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleGetArtistaRequest(
            @PathVariable("id") String id) {

        var artista = artistaRepository.findById(id);

        if (artista.isPresent()) {
            return ResponseEntity.ok(artista.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Artista no encontrado");
    }

    // Actualizar los datos de un artista
    @PutMapping(value = "/artista/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleUpdateArtistaRequest(
            @PathVariable("id") String id,
            @RequestBody Artista artista) {

        // Comprobar si el artista existe
        if (!artistaRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Artista no encontrado");
        }

        // Mantener el ID original y guardar los cambios
        artista._id = id;
        Artista artistaActualizado = artistaRepository.save(artista);

        return ResponseEntity.ok(artistaActualizado);
    }

    // Eliminar un artista por su ID
    @DeleteMapping(value = "/artista/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleDeleteArtistaRequest(
            @PathVariable("id") String id) {

        // Comprobar si el artista existe
        if (!artistaRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Artista no encontrado");
        }

        // Eliminar el artista de MongoDB
        artistaRepository.deleteById(id);

        return ResponseEntity.ok(
                Map.of("mensaje", "Artista eliminado correctamente"));
    }
}