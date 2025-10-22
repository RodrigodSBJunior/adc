package com.itb.inf2dm.adc.model.entity;

public class Usuario {

    private Long id;
    private String nome;
    private String email;
    private String senha;
    private Data dataNascimento;
    private String cpf;
    private String cip;
    private String telefone;
    private String sexo;
    private String logradouro;
     private String nivelAcesso;
    private Boolean codStatus;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNome() {
    return nome;
}

public String setNome(String nome) {
    this.nome = nome;
}

public String getEmail() {
    return email;
}

public String setEmail(String email) {
    this.email = email;
}

public String getSenha() {
    return senha;
}

public String setSenha(String senha) {
    this.senha = senha;
}

public Data getDataNascimento() {
    return dataNascimento;
}

public Data setDataNascimento(Data dataNascimento) {
    this.dataNascimento = dataNascimento;
}

public String getCpf() {
    return cpf;
}

public String setCpf(String cpf) {
    this.cpf = cpf;
}

public String getCip() {
    return cip;
}

public String setCip(String cip) {
    this.cip = cip;
}

public String getTelefone() {
    return telefone;
}

public String setTelefone(String telefone) {
    this.telefone = telefone;
}

public String getSexo() {
    return sexo;
}

public String setSexo(String sexo) {
    this.sexo = sexo;
}

public String getLogradouro() {
    return logradouro;
}

public String setLogradouro(String logradouro) {
    this.logradouro = logradouro;
}

public String getNivelAcesso() {
    return nivelAcesso;
}

public String setNivelAcesso(String nivelAcesso) {
    this.nivelAcesso = nivelAcesso;
}

public Boolean getCodStatus() {
    return codStatus;
}

public Boolean setCodStatus(Boolean codStatus) {
    this.codStatus = codStatus;
} 
