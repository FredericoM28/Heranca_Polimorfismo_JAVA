package exercicio2.model;

import exercicio2.model.abstrata.Veiculo;

public class Carro extends Veiculo {
    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public String mover() {
        return "O carro se move sobre quatro rodas.";
    }
}

