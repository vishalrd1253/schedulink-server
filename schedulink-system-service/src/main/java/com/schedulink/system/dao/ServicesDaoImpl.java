package com.schedulink.system.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.netflix.discovery.converters.Auto;
import com.schedulink.system.entity.Complaint;
import com.schedulink.system.entity.Consultant;
import com.schedulink.system.entity.Hospital;
import com.schedulink.system.repository.ComplaintRepository;
import com.schedulink.system.repository.ConsultantRepository;
import com.schedulink.system.repository.HospitalRepository;


@Repository
public class ServicesDaoImpl implements ServicesDao{
	
	
	@Autowired
	private HospitalRepository hospitalRepository;
	
	@Autowired
	private ConsultantRepository consultantRepository;
	
	@Autowired
	private ComplaintRepository complaintRepository;
	
	
	@Override
	public Hospital saveHospital(Hospital hospital) {
		return hospitalRepository.save(hospital);
	}
	
	@Override
	public Consultant saveConsultant(Consultant consultant) {
		return consultantRepository.save(consultant);
	}
	
	@Override
	public List<Hospital> getAllHospitals(){
		return hospitalRepository
				.findAll();
	}
	
	@Override
	public List<Consultant> getAllConsultants(){
		return consultantRepository
				.findAll();
	}
	
	@Override
	public Complaint saveComplaint(Complaint complaint) {
		return complaintRepository
				.save(complaint);
	}
	
	@Override
	public List<Complaint> getAllComplaints(){
		return complaintRepository
				.findAll();
	}
}
