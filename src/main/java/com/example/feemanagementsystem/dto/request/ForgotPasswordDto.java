package com.example.feemanagementsystem.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor

public class ForgotPasswordDto {
	
	  @NotBlank
	    @Pattern(regexp="^[a-zA-Z0-9._+-]+@gmail\\.com$")
	    String email;
	  @NotBlank
	    String createdPassword;
	  @NotBlank
	    String confirmPassword;

}
