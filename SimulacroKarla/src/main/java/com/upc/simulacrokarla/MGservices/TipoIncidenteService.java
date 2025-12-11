package com.upc.simulacrokarla.MGservices;

import com.upc.simulacrokarla.MGinterfaces.IincidenteService;
import com.upc.simulacrokarla.MGinterfaces.ItipoIncidenteService;
import com.upc.simulacrokarla.MGrepositories.TipoIncidenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TipoIncidenteService implements ItipoIncidenteService {
    @Autowired
    private TipoIncidenteRepository tipoIncidenteRepository;
}
