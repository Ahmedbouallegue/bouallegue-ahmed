package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise() {
        return Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
    }

    @Test
    void addEntreprise() {
        Entreprise e = entreprise();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertSame(e, entrepriseService.addEntreprise(e));
    }

    @Test
    void updateEntreprise() {
        Entreprise e = entreprise();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertSame(e, entrepriseService.updateEntreprise(e));
    }

    @Test
    void deleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise e = entreprise();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(entrepriseService.getEntrepriseById(2L));
    }

    @Test
    void getAllEntreprises() {
        List<Entreprise> list = List.of(entreprise());
        when(entrepriseRepository.findAll()).thenReturn(list);
        assertEquals(list, entrepriseService.getAllEntreprises());
    }
}
