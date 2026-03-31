package com.schedulink.customer.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.customer.entity.ConsultantAppointment;
import com.schedulink.customer.entity.CustomerEntity;
import com.schedulink.customer.entity.HospitalAppointment;
import com.schedulink.customer.entity.WalletEntity;
import com.schedulink.customer.repository.ConsultantAppointmentRepository;
import com.schedulink.customer.repository.CustomerRepository;
import com.schedulink.customer.repository.HospitalAppointmentRepository;
import com.schedulink.customer.repository.WalletRepository;

@Repository
public class CustomerDaoImpl implements CustomerDao{
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private WalletRepository walletRepository;
	
	@Autowired
	private HospitalAppointmentRepository hospitalAppointmentRepository;
	
	@Autowired
	private ConsultantAppointmentRepository consultantAppointmentRepository;
	
	@Override
	public boolean isCustomerIdExists(String emailId) {
		return customerRepository.existsById(emailId);
	}
	
	
	@Override
	public CustomerEntity saveCustomer(CustomerEntity customer) {
		return customerRepository.save(customer);
	}
	
	
	@Override
	public CustomerEntity updateCustomer(CustomerEntity customer) {
		return customerRepository.save(customer);
	}
	
	@Override
	public Optional<CustomerEntity> getCustomerById(String email) {
		return customerRepository.findById(email);
	}
	
	@Override
	public Optional<WalletEntity> getWallet(String email){
		return walletRepository.findById(email);
	}
	
	
	@Override
	public WalletEntity updateWallet(WalletEntity wallet) {
		return walletRepository.save(wallet);
	}
	
	@Override
	public Optional<HospitalAppointment> getAppointByBookingId(String bookingId){
		return hospitalAppointmentRepository
				.findByBookingId(bookingId);
	}
	
	@Override
	public Optional<ConsultantAppointment> getConsultantAppointByBookingId(String bookingId){
		return consultantAppointmentRepository
				.findByBookingId(bookingId);
	}
	
	@Override
	public List<CustomerEntity> getAllCustomers(){
		return customerRepository
				.findAll();
	}
}
