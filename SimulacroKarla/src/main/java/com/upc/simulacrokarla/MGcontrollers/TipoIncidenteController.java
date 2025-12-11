package com.upc.simulacrokarla.MGcontrollers;

import com.upc.simulacrokarla.MGinterfaces.ItipoIncidenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("macedogonzales")
@CrossOrigin(origins = "http://localhost:4200")
public class TipoIncidenteController {
    @Autowired
    private ItipoIncidenteService tipoIncidenteService;
}
