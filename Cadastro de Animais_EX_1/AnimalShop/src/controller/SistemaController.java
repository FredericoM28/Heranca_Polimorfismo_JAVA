package controller;

import java.util.ArrayList;
import java.util.List;
import model.Animal;
import model.Cachorro;
import model.Gato;

public class SistemaController {
    
    private ArrayList<Animal> animais;
    private ArrayList<Gato> gatos;
    private ArrayList<Cachorro> cachorros;

    public SistemaController() {
        animais = FicheiroObjeto.carregar("animais.dat");
        gatos = FicheiroObjeto.carregar("gatos.dat");
        cachorros = FicheiroObjeto.carregar("cachorros.dat");
    }

    public void cadastrarAnimal(Animal animal) {
        animais.add(animal);

        if (animal instanceof Gato) {
            gatos.add((Gato) animal);
        } else if (animal instanceof Cachorro) {
            cachorros.add((Cachorro) animal);
        }

        // para salvar
        FicheiroObjeto.gravar("animais.dat", animais);
        FicheiroObjeto.gravar("gatos.dat", gatos);
        FicheiroObjeto.gravar("cachorros.dat", cachorros);
    }

    public List<Animal> listarAnimais() {
        return animais;
    }

    public List<Gato> listarGatos() {
        return gatos;
    }

    public List<Cachorro> listarCachorros() {
        return cachorros;
    }
}
