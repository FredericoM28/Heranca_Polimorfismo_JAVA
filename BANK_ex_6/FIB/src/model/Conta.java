package model;

import java.io.Serializable;

public interface Conta extends Serializable {
    double calcularTaxa();
    String getNumero();
    String getTipo();
    double getSaldo();
    String getNome();
    String getBi();
}
