package com.sathya.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sathya.service.ISeason_service;

@Controller
public class Show_Season {
	@Autowired
	private ISeason_service service;
	//GIVING MORE THAN ONE REQ PATH VIA AN ARRAY
	@RequestMapping({"/reqPath1","/reqPath3","/reqPath4"})
	public String meth1()
	{
		
		String msg1=service.findTheSeason();
		return "page1";
				
	}
	

	@RequestMapping("reqPath2")
	public String meth2(Map<String,Object>map)
	{
		String Season=service.findTheSeason();
		map.put("findSeason", Season);
		
		return "page2";
				
	}
	//WITHOUT ANY REQ PATH DEFAULT WILL EXECUTE
	/*
	 * @RequestMapping({"/"}) public String meth3() {
	 * 
	 * String msg1=service.findTheSeason(); return "welcome";
	 * 
	 * 
	 * }
	 * 
	 * @RequestMapping public String meth4() {
	 * 
	 * String msg1=service.findTheSeason(); return "welcome";
	 * 
	 * }
	 */

	//  @RequestMapping({"/"})
	@GetMapping("/sathya")
	  public String meth3()
	  {
	  
	  String msg1=service.findTheSeason()
			  ; 
	  return "welcome";
				
	  }
	//@RequestMapping
	@PostMapping("/sathya")
	public String meth4(Map<String,Object>map)
	
	{
		
		map.put("msg","welcome to meth 4" );
		String msg1=service.findTheSeason();
		
		return "welcome";
				
	}


}
