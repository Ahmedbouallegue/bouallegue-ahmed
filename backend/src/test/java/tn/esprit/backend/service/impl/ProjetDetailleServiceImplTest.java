package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    private ProjetDetaille projetDetaille() {
        return ProjetDetaille.builder()
                .id(1L)
                .description("Pipeline CI/CD")
                .technologie("Jenkins")
                .coutProvisoire(1500.0)
                .dateDebut(LocalDate.of(2026, 12, 1))
                .build();
    }

    @Test
    void addProjetDetaille() {
        ProjetDetaille pd = projetDetaille();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        assertSame(pd, projetDetailleService.addProjetDetaille(pd));
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille pd = projetDetaille();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        assertSame(pd, projetDetailleService.updateProjetDetaille(pd));
    }

    @Test
    void deleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille pd = projetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        assertSame(pd, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(projetDetailleService.getProjetDetailleById(2L));
    }

    @Test
    void getAllProjetsDetailles() {
        List<ProjetDetaille> list = List.of(projetDetaille());
        when(projetDetailleRepository.findAll()).thenReturn(list);
        assertEquals(list, projetDetailleService.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet() {
        List<ProjetDetaille> list = List.of(projetDetaille());
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(list);
        assertEquals(list, projetDetailleService.getProjetDetaillesByProjet(3L));
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille pd = projetDetaille();
        Projet projet = Projet.builder().id(3L).sujet("DevOps").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 3L);

        assertSame(projet, result.getProjet());
    }

    @Test
    void assignProjetDetailleToProjetNotFound() {
        when(projetDetailleRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> projetDetailleService.assignProjetDetailleToProjet(9L, 3L));
        verify(projetDetailleRepository, never()).save(any());
    }
}
