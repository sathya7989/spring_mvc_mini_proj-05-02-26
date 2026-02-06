package com.sathya.service;

import java.util.List;

import com.sathya.VO.Doctor_VO;

public interface IDocService {
	
	public String saveDoctor(Doctor_VO objVO);
	public List<Doctor_VO> show_all_doc();
	

}
