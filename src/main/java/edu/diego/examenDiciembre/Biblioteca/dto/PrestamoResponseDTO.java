package edu.diego.examenDiciembre.Biblioteca.dto;

import java.time.LocalDate;

public record PrestamoResponseDTO(Long id, String nombreUsuario, String tituloLibro, LocalDate fecha, Integer dias) {
}
