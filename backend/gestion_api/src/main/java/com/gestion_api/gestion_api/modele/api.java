package com.gestion_api.gestion_api.modele;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "api")
@Getter
@Setter
@NoArgsConstructor
public class api {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
    @Column(length = 50, nullable = false)
    private String nom;

    @NotBlank(message = "L'endpoint est obligatoire")
    @Size(max = 150, message = "L'endpoint ne doit pas dépasser 150 caractères")
    @Pattern(regexp = "^/[-a-zA-Z0-9_/]*$", message = "L'endpoint doit commencer par '/' et ne contenir que des lettres, chiffres, '-' ou '_'")
    @Column(length = 150, nullable = false, unique = true)
    private String endpoint;

    @NotBlank(message = "La méthode est obligatoire")
    @Pattern(regexp = "GET|POST|PUT|DELETE|PATCH", message = "La méthode doit être GET, POST, PUT, DELETE ou PATCH")
    @Column(length = 10, nullable = false)
    private String methode;

    @NotBlank(message = "La version est obligatoire")
    @Pattern(regexp = "^v\\d+(\\.\\d+)?$", message = "La version doit être au format 'v1' ou 'v1.0'")
    @Column(length = 10, nullable = false)
    private String version;

    @NotBlank(message = "La description est obligatoire")
    @Size(max = 150, message = "La description ne doit pas dépasser 150 caractères")
    @Column(length = 150, nullable = false)
    private String description;

    @NotBlank(message = "Le statut est obligatoire")

    @Pattern(regexp = "actif|inactif", message = "Le statut doit être actif ou inactif")    
    @Column(length = 50, nullable = false)
    private String statut;

    @NotNull(message = "La date de création est obligatoire")
    @Column(nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    @NotNull(message = "La date de modification est obligatoire")
    @Column(nullable = false)
    private LocalDateTime dateModification;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
        dateModification = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDateTime.now();
    }

    public void setNom(String nom) { this.nom = nom; }
    public String getNom() { return nom; }

    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }
    public String getEndpoint() { return endpoint; }

    public void setMethode(String methode) { this.methode = methode; }
    public String getMethode() { return methode; }

    public void setVersion(String version) { this.version = version; }
    public String getVersion() { return version; }

    public void setDescription(String description) { this.description = description; }
    public String getDescription() { return description; }

    public void setStatut(String statut) { this.statut = statut; }
    public String getStatut() { return statut; }

    public LocalDateTime getDateModification() { return dateModification; }
    public LocalDateTime getDateCreation() { return dateCreation; }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
   

    public Long getId() { 
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}