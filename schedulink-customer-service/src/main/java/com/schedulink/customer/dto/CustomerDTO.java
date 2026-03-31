package com.schedulink.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                 
@NoArgsConstructor     
@AllArgsConstructor 
@Builder
public class CustomerDTO {
	private String email;       
    private String fullName;
    private String password;
}