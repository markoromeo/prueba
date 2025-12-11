package com.upc.simulacrokarla.MGcontrollers;

import com.upc.simulacrokarla.MGdtos.ReporteDto;
import com.upc.simulacrokarla.MGinterfaces.IincidenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/macedogonzales")
@CrossOrigin(origins = "http://localhost:4200")
public class IncidenteController {
    @Autowired
    private IincidenteService incidenteService;

    @GetMapping("/incidentes")
    @PreAuthorize("ROLE_POLI")
    public List<ReporteDto> verReporteIncidentes() {
        return incidenteService.obtenerReporteCantidadPorTipo();
    }
}
