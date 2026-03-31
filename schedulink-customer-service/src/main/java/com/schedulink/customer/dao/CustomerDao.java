package com.schedulink.customer.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.customer.entity.ConsultantAppointment;
import com.schedulink.customer.entity.CustomerEntity;
import com.schedulink.customer.entity.HospitalAppointment;
import com.schedulink.customer.entity.WalletEntity;

public interface CustomerDao {
	boolean isCustomerIdExists(String emailId);
	CustomerEntity saveCustomer(CustomerEntity customer);
	CustomerEntity updateCustomer(CustomerEntity customer);
	Optional<CustomerEntity> getCustomerById(String email);
	Optional<WalletEntity> getWallet(String email);
	WalletEntity updateWallet(WalletEntity wallet);
	Optional<HospitalAppointment> getAppointByBookingId(String bookingId);
	Optional<ConsultantAppointment> getConsultantAppointByBookingId(String bookingId);
	List<CustomerEntity> getAllCustomers();
}
