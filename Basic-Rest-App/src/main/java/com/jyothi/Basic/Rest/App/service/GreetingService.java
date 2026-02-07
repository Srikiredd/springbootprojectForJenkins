package com.jyothi.Basic.Rest.App.service;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class GreetingService implements IGreetingService{
	@Autowired
	private LocalTime time;

	@Override
	public String Generategreeting() {
		int hour=time.getHour();
		if(hour<12) {
			return "good morning";
		}
		else if(hour<16) {
			return "good afternoon";
		}
		else if(hour<20) {
			return "good evening";
		}
		else {
		
		return "good night";
	}
	}
	
}
