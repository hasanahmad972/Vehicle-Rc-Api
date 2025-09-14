package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.Vehicle;
import com.example.demo.repository.VehicleRepo;

@Service 
public class MyService {
    private final RestTemplate rs=new RestTemplate();
    private VehicleRepo vr;
	public Vehicle getvehicledata(String rcno) {
		String url="https://jsonplaceholder.typicode.com/posts/"+rcno;
		
		Vehicle v= rs.getForObject(url, Vehicle.class);
		if(v!=null) {
			vr.save(v);
		}
		return v;
		
	}
 
}
