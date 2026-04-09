package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotEmpty;

@Document
public class Cliente {
    @Id
    private Long _id;
    @NotEmpty
    private String nome_cliente;
    @NotEmpty
    private String email;
     @NotEmpty
    private String telefone;
     @NotEmpty
    private String cpf_cnpj_cliente;
     @NotEmpty
    private Endereco endereco;
    @NotEmpty
    private java.time.LocalDateTime createdAt;

    
    //Getters and Setters
    /**
     * @return Long return the _id
     */
    public Long get_id() {
        return _id;
    }

    /**
     * @param _id the _id to set
     */
    public void set_id(Long _id) {
        this._id = _id;
    }

    /**
     * @return String return the nome_cliente
     */
    public String getNome_cliente() {
        return nome_cliente;
    }

    /**
     * @param nome_cliente the nome_cliente to set
     */
    public void setNome_cliente(String nome_cliente) {
        this.nome_cliente = nome_cliente;
    }

    /**
     * @return String return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return String return the telefone
     */
    public String getTelefone() {
        return telefone;
    }

    /**
     * @param telefone the telefone to set
     */
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    /**
     * @return String return the cpf_cnpj_cliente
     */
    public String getCpf_cnpj_cliente() {
        return cpf_cnpj_cliente;
    }

    /**
     * @param cpf_cnpj_cliente the cpf_cnpj_cliente to set
     */
    public void setCpf_cnpj_cliente(String cpf_cnpj_cliente) {
        this.cpf_cnpj_cliente = cpf_cnpj_cliente;
    }

    /**
     * @return Endereco return the endereco
     */
    public Endereco getEndereco() {
        return endereco;
    }

    /**
     * @param endereco the endereco to set
     */
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    /**
     * @return java.time.LocalDateTime return the createdAt
     */
    public java.time.LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * @param createdAt the createdAt to set
     */
    public void setCreatedAt(java.time.LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
