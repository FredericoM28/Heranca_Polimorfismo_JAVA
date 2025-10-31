package model;

import java.io.Serializable;

import model.Animal;

public class Gato extends Animal implements Serializable {

    public Gato(String nome, int idade, String tipo) {
        super(nome, idade, tipo);
        
    }

    @Override
    public void fazerSom(){
        
    }
    
}
