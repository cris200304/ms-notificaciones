package com.rednorte.msnotificaciones.service;

import com.rednorte.msnotificaciones.dto.NotificacionRequest;

public interface NotificacionService {

    String enviarEmail(NotificacionRequest request);

    String enviarWhatsapp(NotificacionRequest request);
}