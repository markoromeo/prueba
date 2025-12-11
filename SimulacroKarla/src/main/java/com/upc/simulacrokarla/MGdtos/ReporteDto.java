package com.upc.simulacrokarla.MGdtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReporteDto {
    private String nombre;
    private Long cantidadIncidentes;
}
