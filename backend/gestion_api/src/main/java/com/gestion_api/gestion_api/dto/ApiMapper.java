package com.gestion_api.gestion_api.dto;

import com.gestion_api.gestion_api.modele.api;

public class ApiMapper {

    public static api toEntity(ApiDto dto) {
        api entity = new api();
        entity.setId(dto.getId()); 
        entity.setNom(dto.getNom());
        entity.setEndpoint(dto.getEndpoint()); 
        entity.setMethode(dto.getMethode());
        entity.setVersion(dto.getVersion());
        entity.setDescription(dto.getDescription());
        entity.setStatut(dto.getStatut());
        return entity;
    }

    public static ApiDto toDto(api entity) {
        ApiDto dto = new ApiDto();
        dto.setId(entity.getId()); 
        dto.setNom(entity.getNom()); 
        dto.setEndpoint(entity.getEndpoint());
        dto.setMethode(entity.getMethode());
        dto.setVersion(entity.getVersion());
        dto.setDescription(entity.getDescription());
        dto.setStatut(entity.getStatut());
        dto.setDateModification(entity.getDateModification());
        dto.setDateCreation(entity.getDateCreation());
        return dto;
    }
}