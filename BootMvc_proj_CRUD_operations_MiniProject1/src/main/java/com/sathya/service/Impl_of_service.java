package com.sathya.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.sathya.VO.Doctor_VO;
import com.sathya.entity.Doctor_Details;
import com.sathya.repository.IDoctorRepo;

public class Impl_of_service  implements IDocService{
	@Autowired
	private IDoctorRepo repo;
	@Override
	public String saveDoctor(Doctor_VO objVO) {
		
		Doctor_Details entity=new Doctor_Details();
		
		return null;
	}

}
