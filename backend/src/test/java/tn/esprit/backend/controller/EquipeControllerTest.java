package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController controller;

    private final Equipe equipe = Equipe.builder().id(1L).nom("Alpha").build();

    @Test
    void addEquipe() {
        when(equipeService.addEquipe(equipe)).thenReturn(equipe);
        assertSame(equipe, controller.addEquipe(equipe));
    }

    @Test
    void updateEquipe() {
        when(equipeService.updateEquipe(equipe)).thenReturn(equipe);
        assertSame(equipe, controller.updateEquipe(equipe));
    }

    @Test
    void deleteEquipe() {
        controller.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() {
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);
        assertSame(equipe, controller.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        when(equipeService.getAllEquipes()).thenReturn(List.of(equipe));
        assertEquals(List.of(equipe), controller.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise() {
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(equipe));
        assertEquals(List.of(equipe), controller.getEquipesByEntreprise(5L));
    }

    @Test
    void assignEquipeToEntreprise() {
        when(equipeService.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe);
        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToProjet() {
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(equipe);
        assertSame(equipe, controller.assignEquipeToProjet(1L, 3L));
    }
}
