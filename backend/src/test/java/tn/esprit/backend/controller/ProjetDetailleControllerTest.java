package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController controller;

    private final ProjetDetaille projetDetaille = ProjetDetaille.builder().id(1L).technologie("Jenkins").build();

    @Test
    void addProjetDetaille() {
        when(projetDetailleService.addProjetDetaille(any())).thenAnswer(inv -> inv.getArgument(0));
        LocalDate debut = LocalDate.of(2026, 12, 1);
        ProjetDetaille result = controller.addProjetDetaille(
                new ProjetDetailleRequest(null, "Pipeline CI/CD", "Jenkins", 1500.0, debut));
        assertNull(result.getId());
        assertEquals("Pipeline CI/CD", result.getDescription());
        assertEquals("Jenkins", result.getTechnologie());
        assertEquals(1500.0, result.getCoutProvisoire());
        assertEquals(debut, result.getDateDebut());
    }

    @Test
    void updateProjetDetaille() {
        when(projetDetailleService.updateProjetDetaille(any())).thenAnswer(inv -> inv.getArgument(0));
        ProjetDetaille result = controller.updateProjetDetaille(
                new ProjetDetailleRequest(1L, "Pipeline", "GitLab", 2000.0, null));
        assertEquals(1L, result.getId());
        assertEquals("GitLab", result.getTechnologie());
    }

    @Test
    void deleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() {
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(projetDetaille));
        assertEquals(List.of(projetDetaille), controller.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(projetDetailleService.getProjetDetaillesByProjet(3L)).thenReturn(List.of(projetDetaille));
        assertEquals(List.of(projetDetaille), controller.getProjetDetaillesByProjet(3L));
    }

    @Test
    void assignProjetDetailleToProjet() {
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 3L)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.assignProjetDetailleToProjet(1L, 3L));
    }
}
