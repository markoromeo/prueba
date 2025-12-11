package com.upc.simulacrokarla.MGdtos;

import com.upc.simulacrokarla.MGentities.TipoIncidente;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncidenteDto {
    private Long id;
    @Column(nullable = false)
    private String descripcion;
    @Column(nullable = false)
    private LocalDate precio;
    @Column(nullable = false)
    private String lugar;
    @ManyToOne
    @JoinColumn(name = "tipo_incidente_id", nullable = false)
    private TipoIncidente tipoIncidente;
}
