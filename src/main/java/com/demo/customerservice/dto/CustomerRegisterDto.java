package com.demo.customerservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerRegisterDto {
	@NotBlank(message = "Name is required")
	  @Size(min = 2, max = 50, message = "Name must be between 2 and 50")
	  private String name;
		
	  @NotBlank(message = "Email is required")	
	  @Email(message = "Please provide a valid email address")
	  private String email;
	  private long phone;

  public String getName() {
   return name;
  }

  public void setName(String name) {
   this.name = name;
  }

  public String getEmail() {
   return email;
  }

  public void setEmail(String email) {
   this.email = email;
  }

  public long getPhone() {
   return phone;
  }

  public void setPhone(long phone) {
   this.phone = phone;
  }

  public CustomerRegisterDto() {
   super();
  }

  public CustomerRegisterDto(String name, String email, long phone) {
   super();
   this.name = name;
   this.email = email;
   this.phone = phone;
  }
 }