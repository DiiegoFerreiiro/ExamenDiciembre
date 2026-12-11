package edu.diego.examenDiciembre.Biblioteca.dto;

import java.time.LocalDate;

public record PrestamoRequestDTO(Long usuarioId, Long libroId, LocalDate fecha, Integer dias) {
}