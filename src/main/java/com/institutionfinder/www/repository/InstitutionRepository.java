package com.institutionfinder.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.institutionfinder.www.model.Institutions;

@Repository
public interface InstitutionRepository extends JpaRepository<Institutions, Integer>{

}
