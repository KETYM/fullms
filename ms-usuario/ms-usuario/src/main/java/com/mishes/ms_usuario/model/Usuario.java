package com.mishes.ms_usuario.model;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name="usuarios")
@Data
public class Usuario {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idUser;
    @Column(nullable = false, unique = true)
    private String rutUser;
    private String nombreUser;
    private String apellidoUser;
    private LocalDate fechaContrato;
    private Double salario;





}
