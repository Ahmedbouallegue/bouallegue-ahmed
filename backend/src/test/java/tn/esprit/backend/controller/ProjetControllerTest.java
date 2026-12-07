package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController controller;

    private final Projet projet = Projet.builder().id(1L).sujet("DevOps").build();

    @Test
    void addProjet() {
        when(projetService.addProjet(any())).thenAnswer(inv -> inv.getArgument(0));
        Projet result = controller.addProjet(new ProjetRequest(null, "DevOps"));
        assertNull(result.getId());
        assertEquals("DevOps", result.getSujet());
    }

    @Test
    void updateProjet() {
        when(projetService.updateProjet(any())).thenAnswer(inv -> inv.getArgument(0));
        Projet result = controller.updateProjet(new ProjetRequest(1L, "CI/CD"));
        assertEquals(1L, result.getId());
        assertEquals("CI/CD", result.getSujet());
    }

    @Test
    void deleteProjet() {
        controller.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetById() {
        when(projetService.getProjetById(1L)).thenReturn(projet);
        assertSame(projet, controller.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        when(projetService.getAllProjets()).thenReturn(List.of(projet));
        assertEquals(List.of(projet), controller.getAllProjets());
    }
}
