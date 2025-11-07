package com.example.demo.models;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class FavoritoId implements Serializable {
    private Long usuarioId;
    private Long mangaId;
}
