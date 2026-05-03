package com.mishes.ms_cliente.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "clientes")
@Data
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCli;

    private String rutCli;
    private String nombreCli;
    private String apellidoCli;
    private LocalDate fechaRegistro;
    private LocalDate fechaNacimiento;
    private String correo;
    private String telefono;
}