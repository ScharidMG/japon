package com.example.demo.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.demo.dto.MangaResponse;
import com.example.demo.models.Favorito;
import com.example.demo.models.FavoritoId;
import com.example.demo.models.Manga;
import com.example.demo.models.Usuario;
import com.example.demo.repositories.FavoritoRepository;
import com.example.demo.repositories.MangaRepository;
import com.example.demo.repositories.UsuarioRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;
    private final MangaRepository mangaRepo;
    private final FavoritoRepository favoritoRepo;

    // 6️⃣ Obtener favoritos de un usuario
    public List<MangaResponse> listarFavoritos(String username) {
        Usuario usuario = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Objeto no encontrado"));

        return favoritoRepo.findByUsuarioUsername(username)
                .stream()
                .map(f -> convertir(f.getManga()))
                .collect(Collectors.toList());
    }

    // 7️⃣ Eliminar manga de favoritos
    public List<MangaResponse> eliminarFavorito(String username, Long mangaId) {
        Usuario usuario = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Manga manga = mangaRepo.findById(mangaId)
                .orElseThrow(() -> new RuntimeException("Manga no encontrado"));

        FavoritoId id = new FavoritoId(usuario.getId(), manga.getId());
        Favorito favorito = favoritoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Favorito no encontrado"));

        favoritoRepo.delete(favorito);

        return listarFavoritos(username);
    }

    // 8️⃣ Agregar manga a favoritos
    public List<MangaResponse> agregarFavorito(String username, Long mangaId) {
        Usuario usuario = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Manga manga = mangaRepo.findById(mangaId)
                .orElseThrow(() -> new RuntimeException("Manga no encontrado"));

        if (favoritoRepo.existsByUsuarioUsernameAndMangaId(username, mangaId)) {
            throw new RuntimeException("Favorito ya se encuentra registrado");
        }

        Favorito favorito = Favorito.builder()
                .id(new FavoritoId(usuario.getId(), manga.getId()))
                .usuario(usuario)
                .manga(manga)
                .build();

        favoritoRepo.save(favorito);

        return listarFavoritos(username);
    }

    // Reutilizamos el convertidor del MangaService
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
