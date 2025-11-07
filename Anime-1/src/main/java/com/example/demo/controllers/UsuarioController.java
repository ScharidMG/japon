package com.example.demo.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.MangaResponse;
import com.example.demo.services.UsuarioService;

import java.util.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // 6️⃣ Listar favoritos
    @GetMapping("/{username}/favoritos")
    public ResponseEntity<?> listarFavoritos(@PathVariable String username) {
        try {
            List<MangaResponse> lista = usuarioService.listarFavoritos(username);
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // 7️⃣ Eliminar un manga de favoritos
    @DeleteMapping("/{username}/favoritos/{mangaId}")
    public ResponseEntity<?> eliminarFavorito(@PathVariable String username, @PathVariable Long mangaId) {
        try {
            List<MangaResponse> lista = usuarioService.eliminarFavorito(username, mangaId);
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    // 8️⃣ Agregar un manga a favoritos
    @PostMapping("/{username}/favoritos/{mangaId}")
    public ResponseEntity<?> agregarFavorito(@PathVariable String username, @PathVariable Long mangaId) {
        try {
            List<MangaResponse> lista = usuarioService.agregarFavorito(username, mangaId);
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    private Map<String, Object> errorMsg(String msg) {
        Map<String, Object> err = new HashMap<>();
        err.put("error", true);
        err.put("msg", msg);
        return err;
    }
}

