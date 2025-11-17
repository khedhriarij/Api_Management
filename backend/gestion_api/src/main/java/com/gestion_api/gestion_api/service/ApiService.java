package com.gestion_api.gestion_api.service;

import java.util.List;
import java.util.Optional;

import com.gestion_api.gestion_api.modele.api;

public interface ApiService {
    api creer(api api);
    List<api> lire();
    Optional<api> findById(Long id);
    api modifier(long id, api api);
    String supprimer(long id);
    boolean existeParId(Long id);
}