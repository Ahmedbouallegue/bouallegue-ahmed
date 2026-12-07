package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
        when(entrepriseService.addEntreprise(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, controller.addEntreprise(entreprise));
    }

    @Test
    void updateEntreprise() {
        when(entrepriseService.updateEntreprise(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, controller.updateEntreprise(entreprise));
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
