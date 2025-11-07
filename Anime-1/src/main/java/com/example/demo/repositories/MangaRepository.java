package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Manga;

@Repository
public interface MangaRepository extends JpaRepository<Manga, Long> { }
