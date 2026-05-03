package com.mishes.ms_usuario.dto;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UsuarioDTO {


    @NotBlank(message = "El RUT es obligatorio")
    private String rutUser;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombreUser;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellidoUser;

    @PastOrPresent(message = "La fecha de contrato no puede ser futura")
    private LocalDate fechaContrato;

    @Positive(message = "El salario debe ser mayor a 0")
    private Double salario;
}