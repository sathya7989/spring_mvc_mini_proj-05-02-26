package com.sathya.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class Impl_of_service  implements ISeason_service{

	@Override
	public String findTheSeason() {

		LocalDate ldate=LocalDate.now();
		int month=ldate.getMonthValue();
		
		if (month==1&& month==2&&month==3) {
			return "summer may start";
		} 
		else if(month==4 &&month==5 && month==6)
		{
				return "rainy season";
		}
		
		else
			return"its winter";
	}

}
