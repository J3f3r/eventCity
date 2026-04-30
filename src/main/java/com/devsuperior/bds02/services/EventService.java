package com.devsuperior.bds02.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.bds02.dto.EventDTO;
import com.devsuperior.bds02.entities.City;
import com.devsuperior.bds02.entities.Event;
import com.devsuperior.bds02.repositories.CityRepository;
import com.devsuperior.bds02.repositories.EventRepository;
import com.devsuperior.bds02.services.exceptions.ResourceNotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class EventService {
	
	@Autowired
	private EventRepository repository;
	
	@Autowired
	private CityRepository cityRepository;

//	@Transactional
//	public EventDTO update(Long id, EventDTO dto) {
//		try {
//			Event entity = repository.getReferenceById(id);
//			entity.setName(dto.getName());
//			entity.setDate(dto.getDate());
//	        entity.setUrl(dto.getUrl());
//	     // Aqui buscamos a referencia da cidade usando o cityId que vem no DTO
//	        entity.setCity(cityRepository.getReferenceById(dto.getCityId()));
//	        
//			entity = repository.save(entity);
//			return new EventDTO(entity);
//		}
//		catch(EntityNotFoundException e) {
//			throw new ResourceNotFoundException("Id noy found " + id);
//		}
//	}
	
	@Transactional
	public EventDTO update(Long id, EventDTO dto) {
	    try {
	        // 1. Busca o Evento. Se não existir, o orElseThrow lança a nossa exceção 404.
	        Event entity = repository.findById(id)
	                                 .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: " + id));

	        // 2. Atualiza os dados básicos
	        entity.setName(dto.getName());
	        entity.setDate(dto.getDate());
	        entity.setUrl(dto.getUrl());
	        
	        // 3. Busca a Cidade. Se o cityId do JSON (ex: 7) não existir, lança 404.
	        City city = cityRepository.findById(dto.getCityId())
	                                  .orElseThrow(() -> new ResourceNotFoundException("Cidade não encontrada: " + dto.getCityId()));
	        
	        entity.setCity(city);
	        
	        // 4. Salva e retorna
	        entity = repository.save(entity);
	        return new EventDTO(entity);
	    } 
	    catch (EntityNotFoundException e) {
	        // Catch de segurança para o getReferenceById se ainda usado em outros locais
	        throw new ResourceNotFoundException("Id not found " + id);
	    }
	}
}
