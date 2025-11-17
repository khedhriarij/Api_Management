package com.gestion_api.gestion_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestion_api.gestion_api.modele.api;


@Repository
public interface ApiRepository extends JpaRepository<api,Long> {

}
