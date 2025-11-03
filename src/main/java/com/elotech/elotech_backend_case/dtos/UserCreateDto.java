package com.elotech.elotech_backend_case.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateDto {

    @NotBlank
    @Size(min = 3)
    private String nome;

    @Email
    private String email;

    @NotBlank(message = "Telefone não pode ser vazio")
    private String telefone;
}
