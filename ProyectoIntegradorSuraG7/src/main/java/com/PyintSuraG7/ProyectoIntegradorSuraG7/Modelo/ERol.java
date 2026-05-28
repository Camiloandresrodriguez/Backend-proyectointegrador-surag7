package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "Rol", description = "Roles disponibles para los usuarios.")
public enum ERol {
    ADMIN,
    CLIENTE,
    EMPLEADO
}
