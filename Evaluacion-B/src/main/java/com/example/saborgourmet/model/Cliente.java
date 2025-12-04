package com.example.saborgourmet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "cliente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;
    @Column(length = 12)
    @Size(max = 12)
    private String dni;
    @NotBlank
    private String nombres;
    @NotBlank
    private String apellidos;
    @Size(max = 20)
    private String telefono;
    @Size(max = 100)
    private String correo;
    private boolean activo = true;
}
