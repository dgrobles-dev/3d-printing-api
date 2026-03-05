package com.impresion3dastur.impresion3dastur_spring.dto.auth;
// O en tu paquete de auth: package com.impresion3dastur.impresion3dastur_spring.dto.auth;

import lombok.Data;

@Data
public class PruebaSeguridadDTO {
    private String mensaje;
    private String token;
    private String accesoRutaClientes;
}