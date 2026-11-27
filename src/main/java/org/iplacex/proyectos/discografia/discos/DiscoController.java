package org.iplacex.proyectos.discografia.discos;

import java.util.List;
import java.util.Map;
import org.iplacex.proyectos.discografia.artistas.IArtistaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DiscoController {

    private final IDiscoRepository discoRepository;
    private final IArtistaRepository artistaRepository;

    public DiscoController(IDiscoRepository discoRepository,
            IArtistaRepository artistaRepository) {

        this.discoRepository = discoRepository;
        this.artistaRepository = artistaRepository;
    }

    // Agregar un disco
    @PostMapping(value = "/disco",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandlePostDiscoRequest(
            @RequestBody Disco disco) {

        // Comprobar si el artista existe
        if (disco.idArtista == null ||
                !artistaRepository.existsById(disco.idArtista)) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "Artista no encontrado"));
        }

        // Registrar el nuevo disco
        disco._id = null;
        Disco nuevoDisco = discoRepository.insert(disco);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoDisco);
    }

    // Obtener todos los discos
    @GetMapping(value = "/discos",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> HandleGetDiscosRequest() {

        return ResponseEntity.ok(discoRepository.findAll());
    }

    // Buscar un disco por su ID
    @GetMapping(value = "/disco/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleGetDiscoRequest(
            @PathVariable("id") String id) {

        var disco = discoRepository.findById(id);

        if (disco.isPresent()) {
            return ResponseEntity.ok(disco.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensaje", "Disco no encontrado"));
    }

    // Obtener todos los discos de un artista
    @GetMapping(value = "/artista/{id}/discos",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> HandleGetDiscosByArtistaRequest(
            @PathVariable("id") String id) {

        List<Disco> discos = discoRepository.findDiscosByIdArtista(id);

        return ResponseEntity.ok(discos);
    }
}