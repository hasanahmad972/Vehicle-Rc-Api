package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Vehicle;
import com.example.demo.service.MyService;

@Controller
@RestController
@RequestMapping("/api/vehicle")
public class MyController {
	@Autowired
	MyService ms;
	
	@GetMapping("/{rcno}")
	public Vehicle getrcno(@PathVariable String rcno) {
		Vehicle v=ms.getvehicledata(rcno);
		return v;
	}
	
	}
	
	
	

}
