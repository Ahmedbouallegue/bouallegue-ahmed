package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    private Projet projet() {
        return Projet.builder().id(1L).sujet("DevOps").build();
    }

    @Test
    void addProjet() {
        Projet p = projet();
        when(projetRepository.save(p)).thenReturn(p);
        assertSame(p, projetService.addProjet(p));
    }

    @Test
    void updateProjet() {
        Projet p = projet();
        when(projetRepository.save(p)).thenReturn(p);
        assertSame(p, projetService.updateProjet(p));
    }

    @Test
    void deleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById() {
        Projet p = projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        assertSame(p, projetService.getProjetById(1L));
    }

    @Test
    void getProjetByIdNotFound() {
        when(projetRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(projetService.getProjetById(2L));
    }

    @Test
    void getAllProjets() {
        List<Projet> list = List.of(projet());
        when(projetRepository.findAll()).thenReturn(list);
        assertEquals(list, projetService.getAllProjets());
    }
}
