package com.schedulink.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.service.AdminService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("schedulink/api/system/admin")
public class AdminController {
	@Autowired
	private AdminService adminService;
	
	
	@PostMapping("login/{username}/{password}/{transactionPassword}")
	public ResponseEntity<ApiResponse<String>> loginAuth(
			@PathVariable String username,
			@PathVariable String password,
			@PathVariable String transactionPassword,
			HttpServletRequest request
			){
		
		String response=
				adminService
				.loginAuth(username, password, transactionPassword, request.getRemoteAddr());
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
		
	}
}
