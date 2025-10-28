package org.imc.service;

public class ImcService{

    public Double calcularImc(Pessoa pessoa) {
        Double Peso = pessoa.getPeso();
        Double Altura = pessoa.getAltura();

        Double imc = Peso / Math.pow(Altura, 2);

        return imc;
    }
}

