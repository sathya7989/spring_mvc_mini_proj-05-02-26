package com.sathya.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.sathya.VO.Doctor_VO;
import com.sathya.service.IDocService;

@Controller
public class Show_Doc_Details {
	@Autowired
	 private IDocService service;

	@GetMapping("/home")
	public String show_1_page() {

		return "welcome";
	}

	@GetMapping("/register")
	public String register_doc() {
		return "register";
	}

	@GetMapping("/add")
	public String addDetails(@ModelAttribute("docVO") Doctor_VO ObjVO)
	// @RequestParam(required = false) )
	{

		return "doc_reg_form";
	
	}
	@PostMapping("/add")//Triggered when form is submitted
	public String save_Doctor_Details(@ModelAttribute("docVO") Doctor_VO ObjVO,
										Map<String,Object>map){
				//invoke service method to save the obj
		
							String methRes=service.saveDoctor(ObjVO);
							
							List<Doctor_VO>Obj_VO=service.show_all_doc();
							
							//keep the meth res in attribute Obj
							map.put("methResMsg", methRes);//here save method insertion msg was sending into jsp
							map.put("VO_obj", Obj_VO);//here 
										
									return "register";
											
											
										}
									

	
}
