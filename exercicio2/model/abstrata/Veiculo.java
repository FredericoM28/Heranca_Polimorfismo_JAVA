package exercicio2.model.abstrata;

import java.io.Serializable;

public abstract class Veiculo implements Serializable {
    private String marca;
    private String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public abstract String mover();

    @Override
    public String toString() {
        return "Marca: " + marca + ", Modelo: " + modelo;
    }
}

