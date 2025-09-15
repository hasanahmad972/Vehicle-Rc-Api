package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.exception.IdNotMatched;
import com.example.demo.model.Vehicle;
import com.example.demo.repository.VehicleRepo;

@Service 
public class MyService {
    private final RestTemplate rs=new RestTemplate();
    @Autowired
    private VehicleRepo vr;
	public Vehicle getvehicledata(int rcno) {
		
		Vehicle v=vr.findById(rcno).orElse(null);
		
		
		
		
		if(v==null) {
			String url="https://jsonplaceholder.typicode.com/posts/"+rcno;
			v= rs.getForObject(url, Vehicle.class);
			if(v!=null)
			vr.save(v);
			System.out.println("from api");
		}
		
			if(v==null) {
				 throw new IdNotMatched(rcno);
			}
			
				return v;
		
		
		
		
	}
 
}
