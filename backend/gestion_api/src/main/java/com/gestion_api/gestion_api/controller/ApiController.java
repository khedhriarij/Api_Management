package com.gestion_api.gestion_api.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import com.gestion_api.gestion_api.dto.ApiDto;
import com.gestion_api.gestion_api.dto.ApiMapper;
import com.gestion_api.gestion_api.exception.ApiErrorResponse;
import com.gestion_api.gestion_api.modele.api;
import com.gestion_api.gestion_api.service.ApiService;
import com.gestion_api.gestion_api.utilities.Tools;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api")
@AllArgsConstructor

public class ApiController {

    @Autowired
    ApiService apiService;

  

    
    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody ApiDto apiDto, BindingResult result) {
        System.out.println("Données reçues: " + apiDto.toString()); 
        
        if (result.hasErrors()) {
            List<String> errors = result.getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.toList());
            System.out.println("Erreurs de validation: " + errors);
            return ResponseEntity.badRequest().body(errors);
        }

        api entity = ApiMapper.toEntity(apiDto);
        
        // Validation.verifieApi(entity.getDateCreation());

        api createdApi = apiService.creer(entity);
        return ResponseEntity.ok(ApiMapper.toDto(createdApi));
    }

    @GetMapping("/read")
    public ResponseEntity<List<ApiDto>> read() {
        List<api> apiList = apiService.lire();
        List<ApiDto> dtoList = apiList.stream()
            .map(ApiMapper::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<?> getApiById(@PathVariable String id) {
        if (!Tools.verifParametre(id)) {
            ApiErrorResponse errorResponse = new ApiErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "ID invalide : doit être un nombre"
            );
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }

        Long idLong = Long.parseLong(id);
        Optional<api> apiOptional = apiService.findById(idLong);
        
        if (apiOptional.isEmpty()) {
            ApiErrorResponse errorResponse = new ApiErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "L'API avec l'ID = " + idLong + " n'existe pas"
            );
            return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
        }
        
        return ResponseEntity.ok(ApiMapper.toDto(apiOptional.get()));
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody ApiDto apiDto, BindingResult result) {
        if (result.hasErrors()) {
            List<String> errors = result.getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.toList());
            return ResponseEntity.badRequest().body(errors);
        }

        if (!Tools.verifParametre(id)) {
            throw new NumberFormatException();
        }

        Long idLong = Long.parseLong(id);
        api entity = ApiMapper.toEntity(apiDto);
        api updatedApi = apiService.modifier(idLong, entity);

        return ResponseEntity.ok(ApiMapper.toDto(updatedApi));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiErrorResponse> delete(@PathVariable String id) {
        if (!Tools.verifParametre(id)) {
            throw new NumberFormatException();
        }

        Long idLong = Long.parseLong(id);

        if (!apiService.existeParId(idLong)) {
            ApiErrorResponse errorResponse = new ApiErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "L'API avec l'ID = " + idLong + " n'existe pas"
            );
            return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
        }

        apiService.supprimer(idLong);

        ApiErrorResponse response = new ApiErrorResponse(
            HttpStatus.OK.value(),
            "L'API avec l'ID = " + idLong + " a été supprimée avec succès"
        );

        return ResponseEntity.ok(response);
    }
}