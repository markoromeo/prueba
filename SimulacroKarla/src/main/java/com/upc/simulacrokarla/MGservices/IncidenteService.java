package com.upc.simulacrokarla.MGservices;

import com.upc.simulacrokarla.MGdtos.ReporteDto;
import com.upc.simulacrokarla.MGinterfaces.IincidenteService;
import com.upc.simulacrokarla.MGinterfaces.ItipoIncidenteService;
import com.upc.simulacrokarla.MGrepositories.IncidenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidenteService implements IincidenteService {
    @Autowired
    private IncidenteRepository incidenteRepository;
    @Override
    public List<ReporteDto> obtenerReporteCantidadPorTipo() {
        return incidenteRepository.obtenerReporteCantidadPorTipo();
    }
}
