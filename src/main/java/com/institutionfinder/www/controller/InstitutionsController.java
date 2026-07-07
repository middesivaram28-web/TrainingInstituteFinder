package com.institutionfinder.www.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.institutionfinder.www.model.Institutions;
import com.institutionfinder.www.service.InstitutionService;

@RestController
@RequestMapping("/institutions")
public class InstitutionsController {
	
	InstitutionService service;
	@PostMapping("/add")
	public Institutions create(@RequestBody Institutions inst)
	{
		return service.create(inst);
	}
}
