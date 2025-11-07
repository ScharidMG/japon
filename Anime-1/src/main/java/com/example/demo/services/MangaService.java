package com.example.demo.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.demo.dto.MangaRequestDto;
import com.example.demo.dto.MangaResponse;
import com.example.demo.models.Manga;
import com.example.demo.models.Pais;
import com.example.demo.models.Tipo;
import com.example.demo.repositories.FavoritoRepository;
import com.example.demo.repositories.MangaRepository;
import com.example.demo.repositories.PaisRepository;
import com.example.demo.repositories.TipoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MangaService {

    private final MangaRepository mangaRepo;
    private final PaisRepository paisRepo;
    private final TipoRepository tipoRepo;
    private final FavoritoRepository favoritoRepo;

    public List<MangaResponse> listar() {
        return mangaRepo.findAll().stream()
                .map(this::convertir)
                .collect(Collectors.toList());
    }

    public MangaResponse obtenerPorId(Long id) {
        Manga manga = mangaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Objeto no encontrado"));
        return convertir(manga);
    }

    public MangaResponse crear(MangaRequestDto req) {
        // Validaciones
        Pais pais = paisRepo.findById(req.getPaisId())
                .orElseThrow(() -> new RuntimeException("Pais no existe"));
        Tipo tipo = tipoRepo.findById(req.getTipoId())
                .orElseThrow(() -> new RuntimeException("Tipo no existe"));

        Manga manga = Manga.builder()
                .nombre(req.getNombre())
                .fechaLanzamiento(java.time.LocalDate.parse(req.getFechaLanzamiento()))
                .temporadas(req.getTemporadas())
                .anime(req.getAnime() ? 1 : 0)
                .juego(req.getJuego() ? 1 : 0)
                .pelicula(req.getPelicula() ? 1 : 0)
                .pais(pais)
                .tipo(tipo)
                .build();

        mangaRepo.save(manga);
        return convertir(manga);
    }

    public MangaResponse actualizar(Long id, MangaRequestDto req) {
        Manga manga = mangaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Objeto no encontrado"));

        Pais pais = paisRepo.findById(req.getPaisId())
                .orElseThrow(() -> new RuntimeException("Pais no existe"));
        Tipo tipo = tipoRepo.findById(req.getTipoId())
                .orElseThrow(() -> new RuntimeException("Tipo no existe"));

        manga.setNombre(req.getNombre());
        manga.setFechaLanzamiento(java.time.LocalDate.parse(req.getFechaLanzamiento()));
        manga.setTemporadas(req.getTemporadas());
        manga.setAnime(req.getAnime() ? 1 : 0);
        manga.setJuego(req.getJuego() ? 1 : 0);
        manga.setPelicula(req.getPelicula() ? 1 : 0);
        manga.setPais(pais);
        manga.setTipo(tipo);

        mangaRepo.save(manga);
        return convertir(manga);
    }

    public MangaResponse eliminar(Long id) {
        Manga manga = mangaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Objeto no encontrado"));

        // Validar si tiene usuarios asociados
        if (favoritoRepo.existsByMangaId(id)) {
            throw new RuntimeException("Manga tiene usuarios asociados");
        }

        mangaRepo.delete(manga);
        return convertir(manga);
    }

    private MangaResponse convertir(Manga m) {
        return MangaResponse.builder()
                .id(m.getId())
                .nombre(m.getNombre())
                .fechaLanzamiento(m.getFechaLanzamiento().toString())
                .temporadas(m.getTemporadas())
                .pais(m.getPais().getNombre())
                .anime(m.getAnime() == 1)
                .juego(m.getJuego() == 1)
                .pelicula(m.getPelicula() == 1)
                .tipo(m.getTipo().getNombre())
                .build();
    }

}
