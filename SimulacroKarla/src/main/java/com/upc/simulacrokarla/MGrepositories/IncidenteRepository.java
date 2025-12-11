package com.upc.simulacrokarla.MGrepositories;

import com.upc.simulacrokarla.MGdtos.ReporteDto;
import com.upc.simulacrokarla.MGentities.Incidente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidenteRepository extends JpaRepository<Incidente,Long> {
    @Query("SELECT new com.upc.simulacrokarla.MGdtos.ReporteDto(t.nombre, COUNT(i)) " +
            "FROM Incidente i JOIN i.tipoIncidente t " +
            "GROUP BY t.nombre")
    List<ReporteDto> obtenerReporteCantidadPorTipo();
}