package org.imc.interfaces;

public interface IPessoa {
    String Nome = "";
    Double Peso = 0.00;
    Double Altura = 0.00;

    //Getters and Setters
    public Double getPeso();

    public void setPeso(Double peso);

    public Double getAltura();

    public void setAltura(Double altura);

    public String getNome();

    public void setNome(String nome);

    public Double calcularImc();

}
