package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Favorito;
import com.example.demo.models.FavoritoId;

@Repository
public interface FavoritoRepository extends JpaRepository<Favorito, FavoritoId> {
    List<Favorito> findByUsuarioUsername(String username);
    boolean existsByMangaId(Long mangaId);
    boolean existsByUsuarioUsernameAndMangaId(String username, Long mangaId);
}
