package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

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
        when(projetDetailleService.addProjetDetaille(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.addProjetDetaille(projetDetaille));
    }

    @Test
    void updateProjetDetaille() {
        when(projetDetailleService.updateProjetDetaille(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.updateProjetDetaille(projetDetaille));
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
