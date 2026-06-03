package com.rednorte.msnotificaciones.controller;

import com.rednorte.msnotificaciones.dto.NotificacionRequest;
import com.rednorte.msnotificaciones.service.NotificacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService notificacionService;

    @PostMapping("/email")
    public String enviarEmail(
            @Valid @RequestBody NotificacionRequest request) {

        return notificacionService.enviarEmail(request);
    }

    @PostMapping("/whatsapp")
    public String enviarWhatsapp(
            @Valid @RequestBody NotificacionRequest request) {

        return notificacionService.enviarWhatsapp(request);
    }
}