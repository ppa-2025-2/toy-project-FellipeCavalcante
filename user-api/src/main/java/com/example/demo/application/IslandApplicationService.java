package com.example.demo.application;

import com.example.demo.controller.dto.NewIslandDTO;
import com.example.demo.domain.IslandDomainService;
import com.example.demo.domain.exceptions.NotFoundException;
import com.example.demo.repository.IslandRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.entity.Island;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;


@Service
public class IslandApplicationService {
    private final IslandRepository islandRepository;
    private final UserRepository userRepository;
    private final IslandDomainService islandDomainService;

    public IslandApplicationService(IslandRepository islandRepository, UserRepository userRepository, IslandDomainService islandDomainService) {
        this.islandRepository = islandRepository;
        this.userRepository = userRepository;
        this.islandDomainService = islandDomainService;
    }

    public Island create(@Valid NewIslandDTO newIslandDTO) {
        var island = islandDomainService.createIsland(newIslandDTO);

        return islandRepository.save(island);
    }


    @Transactional
    public void alocarWorkstationDisponivel(Integer userId) {

        final var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException());

        final var islands = islandRepository.findIslandWithAvailableWorkstations();

        if (islands.isEmpty()) {
            throw new IllegalStateException("Nenhuma workstation disponível.");
        }

        Island freeIsland = islandDomainService.selecionarIslandParaAlocacao(islands);

        islandDomainService.alocarUsuarioNaIsland(freeIsland, user);

        islandRepository.save(freeIsland);
    }
}
