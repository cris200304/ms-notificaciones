package com.rednorte.msnotificaciones.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NotificacionRequest {

    @NotBlank
    private String destinatario;

    @NotBlank
    private String mensaje;
}