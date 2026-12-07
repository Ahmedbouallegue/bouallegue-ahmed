package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

public record EquipeRequest(Long id, String nom, String specialite, IdRef entreprise) {

    public Equipe toEntity() {
        return Equipe.builder()
                .id(id)
                .nom(nom)
                .specialite(specialite)
                .entreprise(entreprise != null ? Entreprise.builder().id(entreprise.id()).build() : null)
                .build();
    }
}
