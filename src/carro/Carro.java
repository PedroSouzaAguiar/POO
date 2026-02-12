package carro;

public class Carro {
    int cavalos;
    String cor;
    String trasmissao;
    String montadora;
    int capacidadetanque;
    int combustivel;
    int kmporlitro;

    void abastecer (int litros){
        combustivel = combustivel + litros;
    }

    int autonomiaCombustivel(){
        int autonomia = kmporlitro * combustivel;
        return autonomia;
    }
}
