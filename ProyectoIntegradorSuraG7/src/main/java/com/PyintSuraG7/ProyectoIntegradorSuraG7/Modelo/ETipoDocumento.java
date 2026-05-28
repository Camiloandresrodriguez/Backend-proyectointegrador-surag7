package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "TipoDocumento", description = "Tipos de documento soportados por el sistema.")
public enum ETipoDocumento {
    CC,
    TI,
    PASAPORTE,
    RC,
    CE,
    PE
}
