package com.itb.inf2dm.adc.model.entity;

public class Agenda {

    private Long id;
    private Long usuarioId;
    private Data dataAgenda;
    private String horaAgenda;
    private String informacoes;
    private Data dataCadastro;
    private String statusAgenda;
    private Boolean codStatus;

public Long getId() {
    return id;
}

public Long setId(Long id) {
    this.id = id;
}

public Long getUsuarioId() {
    return usuarioId;
}

public Long setUsuarioId(Long usuarioId) {
    this.usuarioId = usuarioId;
}

public Data getDataAgenda() {
    return dataAgenda;
}

public Data setDataAgenda(Data dataAgenda) {
    this.dataAgenda = dataAgenda;
}

public String getHoraAgenda() {
    return horaAgenda;
}

public String setHoraAgenda(String horaAgenda) {
    this.horaAgenda = horaAgenda;
}

public String getInformacoes() {
    return informacoes;
}

public String setInformacoes(String informacoes) {
    this.informacoes = informacoes;
}

public Data getDataCadastro() {
    return dataCadastro;
}

public Data setDataCadastro(Data dataCadastro) {
    this.dataCadastro = dataCadastro;
}

public String getStatusAgenda() {
    return statusAgenda;
}

public String setStatusAgenda(String statusAgenda) {
    this.statusAgenda = statusAgenda;
}

public Boolean getCodStatus() {
    return codStatus;
}

public Boolean setCodStatus(Boolean codStatus) {
    this.codStatus = codStatus;
}
