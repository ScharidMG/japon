package com.example.demo.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.MangaRequestDto;
import com.example.demo.dto.MangaResponse;
import com.example.demo.services.MangaService;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/mangas")
@RequiredArgsConstructor
public class MangaController {

    private final MangaService mangaService;

    // 1️⃣ Obtener todos los mangas
    @GetMapping
    public ResponseEntity<?> listar() {
        try {
            List<MangaResponse> lista = mangaService.listar();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // 2️⃣ Obtener un manga por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        try {
            MangaResponse manga = mangaService.obtenerPorId(id);
            return ResponseEntity.ok(manga);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // 3️⃣ Crear nuevo manga
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody MangaRequestDto request) {
        try {
            MangaResponse manga = mangaService.crear(request);
            return ResponseEntity.ok(manga);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // 4️⃣ Actualizar un manga existente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody MangaRequestDto request) {
        try {
            MangaResponse manga = mangaService.actualizar(id, request);
            return ResponseEntity.ok(manga);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // 5️⃣ Eliminar un manga
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            MangaResponse manga = mangaService.eliminar(id);
            return ResponseEntity.ok(manga);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // Método para estructurar mensajes de error como pide el parcial
    private Map<String, Object> errorMsg(String msg) {
        Map<String, Object> err = new HashMap<>();
        err.put("error", true);
        err.put("msg", msg);
        return err;
    }
}

