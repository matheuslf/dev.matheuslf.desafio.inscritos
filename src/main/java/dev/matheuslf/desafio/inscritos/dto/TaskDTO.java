package dev.matheuslf.desafio.inscritos.dto;

import dev.matheuslf.desafio.inscritos.enums.Priority;
import dev.matheuslf.desafio.inscritos.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskDTO(
        @NotBlank(message = "O titulo é obrigatório.")
        @Size(min = 5, max = 150, message = "O titulo deve ter entre 5 e 150 caracteres.")
        String title,
        String description,
        Status status,
        Priority priority,
        LocalDate dueDate,
        ProjectDTO projectDTO
)
{}
