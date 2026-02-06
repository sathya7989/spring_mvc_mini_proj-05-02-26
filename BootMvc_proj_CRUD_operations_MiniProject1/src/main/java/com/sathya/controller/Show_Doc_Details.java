package com.sathya.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import com.sathya.BootMvcProjCrudOperationsMiniProject1Application;
import com.sathya.VO.Doctor_VO;

@Controller
public class Show_Doc_Details {

	private final BootMvcProjCrudOperationsMiniProject1Application bootMvcProjCrudOperationsMiniProject1Application;

	Show_Doc_Details(
			BootMvcProjCrudOperationsMiniProject1Application bootMvcProjCrudOperationsMiniProject1Application) {
		this.bootMvcProjCrudOperationsMiniProject1Application = bootMvcProjCrudOperationsMiniProject1Application;
	}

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

}
