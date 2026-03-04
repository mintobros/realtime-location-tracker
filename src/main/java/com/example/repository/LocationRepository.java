package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.LocationEntity;

public interface LocationRepository extends JpaRepository<LocationEntity, Long> {}
