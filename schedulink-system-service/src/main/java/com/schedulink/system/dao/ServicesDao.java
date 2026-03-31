package com.schedulink.system.dao;

import java.util.List;

import com.schedulink.system.entity.Complaint;
import com.schedulink.system.entity.Consultant;
import com.schedulink.system.entity.Hospital;

public interface ServicesDao {
	Hospital saveHospital(Hospital hospital);
	Consultant saveConsultant(Consultant consultant);
	List<Hospital> getAllHospitals();
	List<Consultant> getAllConsultants();
	Complaint saveComplaint(Complaint complaint);
	List<Complaint> getAllComplaints();
}
