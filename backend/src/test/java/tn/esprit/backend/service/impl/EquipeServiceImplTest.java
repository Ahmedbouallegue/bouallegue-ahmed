package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    private Equipe equipe() {
        return Equipe.builder().id(1L).nom("Alpha").specialite("Java").projets(new ArrayList<>()).build();
    }

    @Test
    void addEquipe() {
        Equipe e = equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, equipeService.addEquipe(e));
    }

    @Test
    void updateEquipe() {
        Equipe e = equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, equipeService.updateEquipe(e));
    }

    @Test
    void deleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById() {
        Equipe e = equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeByIdNotFound() {
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(equipeService.getEquipeById(2L));
    }

    @Test
    void getAllEquipes() {
        List<Equipe> list = List.of(equipe());
        when(equipeRepository.findAll()).thenReturn(list);
        assertEquals(list, equipeService.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise() {
        List<Equipe> list = List.of(equipe());
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(list);
        assertEquals(list, equipeService.getEquipesByEntreprise(5L));
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe e = equipe();
        Entreprise entreprise = Entreprise.builder().id(5L).nom("Esprit").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertSame(entreprise, result.getEntreprise());
    }

    @Test
    void assignEquipeToEntrepriseEquipeNotFound() {
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> equipeService.assignEquipeToEntreprise(9L, 5L));
        verify(equipeRepository, never()).save(any());
    }

    @Test
    void assignEquipeToProjet() {
        Equipe e = equipe();
        Projet projet = Projet.builder().id(3L).sujet("DevOps").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertTrue(result.getProjets().contains(projet));
    }

    @Test
    void assignEquipeToProjetProjetNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe()));
        when(projetRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> equipeService.assignEquipeToProjet(1L, 9L));
        verify(equipeRepository, never()).save(any());
    }
}
