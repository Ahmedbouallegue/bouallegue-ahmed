package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController controller;

    private final Entreprise entreprise = Entreprise.builder().id(1L).nom("Esprit").build();

    @Test
    void addEntreprise() {
        when(entrepriseService.addEntreprise(any())).thenAnswer(inv -> inv.getArgument(0));
        Entreprise result = controller.addEntreprise(new EntrepriseRequest(null, "Esprit", "Tunis"));
        assertNull(result.getId());
        assertEquals("Esprit", result.getNom());
        assertEquals("Tunis", result.getAdresse());
    }

    @Test
    void updateEntreprise() {
        when(entrepriseService.updateEntreprise(any())).thenAnswer(inv -> inv.getArgument(0));
        Entreprise result = controller.updateEntreprise(new EntrepriseRequest(1L, "Esprit", "Ariana"));
        assertEquals(1L, result.getId());
        assertEquals("Ariana", result.getAdresse());
    }

    @Test
    void deleteEntreprise() {
        controller.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() {
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise);
        assertSame(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises() {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(entreprise));
        assertEquals(List.of(entreprise), controller.getAllEntreprises());
    }
}
