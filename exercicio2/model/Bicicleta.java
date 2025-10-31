package exercicio2.model;

import exercicio2.model.abstrata.Veiculo;

public class Bicicleta extends Veiculo {
    public Bicicleta(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public String mover() {
        return "A bicicleta se move com a força das pernas.";
    }
}

