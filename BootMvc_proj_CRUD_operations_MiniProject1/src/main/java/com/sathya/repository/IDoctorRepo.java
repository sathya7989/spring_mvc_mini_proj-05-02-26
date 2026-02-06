package com.sathya.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sathya.entity.Doctor_Details;

public interface IDoctorRepo extends JpaRepository<Doctor_Details, Integer> {

}
