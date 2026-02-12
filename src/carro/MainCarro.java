package carro;

public class MainCarro {
    static void main(String[] args) {

        Carro corolla = new Carro();
        corolla.cavalos = 200;
        corolla.cor = "prata";
        corolla.montadora = "Toyota";
        corolla.trasmissao = "automatico";
        corolla.capacidadetanque = 50;
        corolla.combustivel = 0;

        System.out.println("Corolla tem: " + corolla.combustivel);

        corolla.abastecer(30);

        System.out.println("Corolla tem (Depois de abastecer): " + corolla.combustivel);
    }
}
