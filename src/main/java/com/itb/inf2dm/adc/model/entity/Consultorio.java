package com.itb.inf2dm.adc.model.entity;

public class Consultorio {

    private Long id;
    private Long usuarioId;
    private String nome;
    private String cep;
    private String endereco;
    private String bairro;
    private String cidade;
    private String numero;
    private String complemento;
    private String telefone;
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

public String getNome() {
    return nome;
}

public String setNome(String nome) {
    this.nome = nome;
}

public String getCep() {
    return cep;
}

public String setCep(String cep) {
    this.cep = cep;
}

public String getEndereco() {
    return endereco;
}

public String setEndereco(String endereco) {
    this.endereco = endereco;
}

public String getBairro() {
    return bairro;
}

public String setBairro(String bairro) {
    this.bairro = bairro;
}

public String getCidade() {
    return cidade;
}

public String setCidade(String cidade) {
    this.cidade = cidade;
}

public String getNumero() {
    return numero;
}

public String setNumero(String numero) {
    this.numero = numero;
}

public String getComplemento() {
    return complemento;
}

public String setComplemento(String complemento) {
    this.complemento = complemento;
}

public String getTelefone() {
    return telefone;
}

public String setTelefone(String telefone) {
    this.telefone = telefone;
}

public Boolean getCodStatus() {
    return codStatus;
}

public Boolean setCodStatus(Boolean codStatus){
    this.codStatus = codStatus;
}