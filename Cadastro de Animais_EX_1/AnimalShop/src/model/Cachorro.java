package model;

import java.io.Serializable;

import model.Animal;


public class Cachorro extends Animal implements Serializable {

    public Cachorro(String nome, int idade, String tipo) {
        super(nome, idade, tipo);  
    }

    @Override
    public void fazerSom(){
        
    }
    
}
