package com.schedulink.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDetailsDto {
	private String email;
	private String fullName;
	private String Address;
	private String pincode;
	private Double walletPoints;
}
