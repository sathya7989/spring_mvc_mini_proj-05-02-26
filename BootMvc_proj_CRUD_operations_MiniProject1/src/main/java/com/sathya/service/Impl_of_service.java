package com.sathya.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.VO.Doctor_VO;
import com.sathya.entity.Doctor_Details;
import com.sathya.repository.IDoctorRepo;

@Service
public class Impl_of_service  implements IDocService{
	@Autowired
	private IDoctorRepo repo;
	@Override
	public String saveDoctor(Doctor_VO objVO) {
		
		Doctor_Details entity=new Doctor_Details();
		//convert ObjVO into(source)into target(target)
		//Copy the property values of the given source bean into the target bean.
		BeanUtils.copyProperties(objVO, entity);
		
		//save the target bean by using save()method
		
		int idval=repo.save(entity).getDoc_id();
		
		
		return "The Doctor is saved with Id:->"+idval ;
	}
	@Override
	public List<Doctor_VO> show_all_doc() {
		//Fetch all Doctor_Details (Entity) records from DB and convert them into Doctor_VO (Value Object) list, then return that list.
		List<Doctor_Details>list_of_doc_entity=repo.findAll();//repo.findAll() hits the database,Returns all rows from doctor_details table
		
		ArrayList<Doctor_VO>list_of_VO=new ArrayList<>();//This list will finally be returned/Initially empty

		list_of_doc_entity.forEach((entity)->{
			//create VO calss obj manually
			
			Doctor_VO ObjVO=new Doctor_VO();
			
			//copy source bean into target bean(i.e one class obj ->another class obj)
			//list_of_doc_entity->list_of_doc_entity dont do this cuz they are lists not objects
			BeanUtils.copyProperties(entity, ObjVO);//Copy fields from Doctor_Details Into Doctor_VO
			//now the all doc details of entity class obj are stored in Vo class obj
			
			list_of_VO.add(ObjVO);//store in a list cuz we want to return it to the method
			
		}
				);

		return list_of_VO;
	}

}
