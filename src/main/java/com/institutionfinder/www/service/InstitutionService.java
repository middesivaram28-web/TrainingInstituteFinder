package com.institutionfinder.www.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.institutionfinder.www.model.Institutions;
import com.institutionfinder.www.repository.InstitutionRepository;

@Service
public class InstitutionService {
	
	@Autowired
	InstitutionRepository repo;
	
	public Institutions create(Institutions inst)
	{
		return repo.save(inst);
	}
}
