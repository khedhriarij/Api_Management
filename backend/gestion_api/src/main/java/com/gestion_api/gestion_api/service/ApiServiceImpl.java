package com.gestion_api.gestion_api.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gestion_api.gestion_api.modele.api;
import com.gestion_api.gestion_api.repository.ApiRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ApiServiceImpl implements ApiService {
    
    @Autowired
    private ApiRepository apiRepository; 

    @Override
    public api creer(api api) {
        return apiRepository.save(api);
    }

    @Override
    public List<api> lire() {
        return apiRepository.findAll();
    }

    @Override
    public Optional<api> findById(Long id) {
        return apiRepository.findById(id);
    }

    @Override
    public api modifier(long id, api nouvelleApi) {
        return apiRepository.findById(id)
            .map(a -> {
                a.setNom(nouvelleApi.getNom());
                a.setEndpoint(nouvelleApi.getEndpoint());
                a.setMethode(nouvelleApi.getMethode());
                a.setVersion(nouvelleApi.getVersion());
                a.setDescription(nouvelleApi.getDescription());
                a.setStatut(nouvelleApi.getStatut());
                a.setDateModification(LocalDateTime.now());
                return apiRepository.save(a);
            })
            .orElseThrow(() -> new RuntimeException("API avec id " + id + " non trouvée"));
    }

    @Override
    public String supprimer(long id) {
        try {
            apiRepository.deleteById(id);
            return "Api supprimée !";
        } catch (Exception e) {
            return "erreur";
        }
    }

    @Override
    public boolean existeParId(Long id) {
        return apiRepository.existsById(id);
    }
}