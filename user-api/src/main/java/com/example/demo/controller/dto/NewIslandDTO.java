package com.example.demo.controller.dto;

import com.example.demo.repository.entity.Island;
import com.example.demo.repository.entity.Workstation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record NewIslandDTO(
        @NotNull(message = "A descrição é obrigatória")
        @NotBlank(message = "Não pode ser composta apenas de espaços")
        String description,
        @NotNull(message = "A disposição é obrigatória")
        Island.Disposition disposition,
        Set<Workstation> workstations
) {
}
