package org.imc.service;

import org.imc.interfaces.IPessoa;

public class Pessoa implements IPessoa {
    private String Nome = "";
    private Double Peso = 0.0;
    private Double Altura = 0.0;

    public Pessoa(String Nome, Double Peso, Double Altura) {
        this.Nome = Nome;
        this.Peso = Peso;
        this.Altura = Altura;
    }

    public Pessoa() {
    }

    //Getters and Setters
    public Double getPeso() {
        return Peso;
    }

    public void setPeso(Double peso) {
        Peso = peso;
    }

    public Double getAltura() {
        return Altura;
    }

    public void setAltura(Double altura) {
        Altura = altura;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public Double calcularImc() {
        ImcService imcService = new ImcService();
        return imcService.calcularImc(this);
    }
}
