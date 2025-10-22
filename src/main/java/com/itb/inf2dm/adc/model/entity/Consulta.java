package com.itb.inf2dm.adc.model.entity;

public class Consulta {

    private Long id;
    private Data dataconsulta;
    private String horaConsulta;
    private String tipoConsulta;
    private Long consultorioId;
    private Long usuarioId;
    private Long agendaId;
    private Boolean codStatus;


public Long getId() {
    return id;
}

public Long setId(Long id) {
    this.id = id;
}

public Data getDataconsulta() {
    return dataconsulta;
}

public Data setDataconsulta(Data dataconsulta) {
    this.dataconsulta = dataconsulta;
}

public String getHoraConsulta() {
    return horaConsulta;
}

public String setHoraConsulta(String horaConsulta) {
    this.horaConsulta = horaConsulta;
}

public String getTipoConsulta() {
    return tipoConsulta;
}

public String setTipoConsulta(String tipoConsulta) {
    this.tipoConsulta = tipoConsulta;
}

public Boolean getCodStatus() {
    return codStatus;
}

public Long getConsultorioId() {
    return consultorioId;
}

public Long setConsultorioId(Long consultorioId) {
    this.consultorioId = consultorioId;
}

public Long getUsuarioId() {
    return usuarioId;
}

public Long setUsuarioId(Long usuarioId) {
    this.usuarioId = usuarioId;
}

public Long getAgendaId() {
    return agendaId;
}

public Long setAgendaId(Long agendaId) {
    this.agendaId = agendaId;
}

public Boolean setCodStatus(Boolean codStatus) {
    this.codStatus = codStatus;
}

