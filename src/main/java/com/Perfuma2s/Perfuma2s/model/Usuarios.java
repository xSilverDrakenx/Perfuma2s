package com.Perfuma2s.Perfuma2s.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "Usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuarios
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_usuario;

    @NotNull(message = "el documento es obligatorio")
    private Integer documento;

    @NotBlank(message = "el apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "el nombre es olbigatorio")
    private String nombre;

    @NotBlank(message = "el correo es obligatorio")
    @Column(name = "correo")
    private String correo;

    @NotBlank(message = "el telefono es olbigatorio")
    private String telefono;

    @NotBlank(message = "la contrasena es olbigatorio")
    private String contrasena;

    private Long rol;

}
