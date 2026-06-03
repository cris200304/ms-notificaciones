package com.rednorte.msnotificaciones.service;

import com.rednorte.msnotificaciones.dto.NotificacionRequest;
import org.springframework.stereotype.Service;

@Service
public class NotificacionServiceImpl implements NotificacionService {

    @Override
    public String enviarEmail(NotificacionRequest request) {

        return "Email enviado a: "
                + request.getDestinatario()
                + " | Mensaje: "
                + request.getMensaje();
    }

    @Override
    public String enviarWhatsapp(NotificacionRequest request) {

        return "WhatsApp enviado a: "
                + request.getDestinatario()
                + " | Mensaje: "
                + request.getMensaje();
    }
}