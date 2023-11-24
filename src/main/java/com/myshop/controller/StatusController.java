package com.myshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.myshop.model.Status;
import com.myshop.service.StatusService;

@RestController
public class StatusController {
	
	@Autowired
	private StatusService statusService;
	
	@GetMapping("/status/ping")
	public String ping()  {
		return "Yes, I am working";
	}
    
    @PostMapping(path= "/status/add", consumes = "application/json", produces= "application/json")
    public Status addStatus(@RequestBody Status status){
     return statusService.save(status);
    }

}
