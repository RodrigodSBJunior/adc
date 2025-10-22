package com.itb.inf2dm.adc.controller;

import com.itb.inf2dm.adc.model.entity.Consulta;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

   @RestController
   @RequestMapping("/api/v1/consultas")

public class ConsultaController {

    List<Consulta> consultas = new ArrayList<>();

@GetMapping
public List<Consulta> findall() {
    
    Consulta c1 = new Consulta();
    c1.setDataconsulta(new Data(15, 6, 2024));
    c1.setHoraConsulta("10:00");
    c1.setTipoConsulta("Consulta Onlline");
    c1.setConsultorioId(10);
    c1.setUsuarioId(5);
    c1.setAgendaId(3);

    consultas.add(c1);
    return consultas;
}
}