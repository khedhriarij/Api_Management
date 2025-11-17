package com.gestion_api.gestion_api.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class ApiDto {
    private Long id;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;

    @NotBlank
    @Size(min = 2, max = 50)
    private String nom;

    @NotBlank
    @Size(max = 150)
    private String endpoint;

    @NotBlank
    private String methode;

    @NotBlank
    private String version;

    @NotBlank
    private String description;
    
    @Pattern(regexp = "actif|inactif", message = "Le statut doit être 'actif' ou 'inactif'")
    @Column(length = 50, nullable = false)
    @NotBlank
    private String statut;

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getMethode() {
        return methode;
    }

    public void setMethode(String methode) {
        this.methode = methode;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}