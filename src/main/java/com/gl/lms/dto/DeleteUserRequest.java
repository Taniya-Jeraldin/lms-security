package com.gl.lms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DeleteUserRequest {

    @Email(message = "Email should be in valid format")
    @NotBlank(message = "Email should not be blank")
    private String email;
}