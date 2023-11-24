package com.myshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myshop.model.Status;
import com.myshop.repository.StatusRepository;

@Service
public class StatusService {
	@Autowired
    private StatusRepository statusRepository;

	public Status save(Status status){
        return statusRepository.save(status);
    }
    
    public void delete(Status status) {
    }
    
    public Status get(Integer id) {
    	return statusRepository.findById(id).orElse(null);
    }
}