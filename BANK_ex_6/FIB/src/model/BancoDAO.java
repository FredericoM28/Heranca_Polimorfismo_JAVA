package model;

import java.io.*;
import java.util.ArrayList;

public class BancoDAO {
    private static final String FILE = "contas_fib.dat";

    public static void salvar(ArrayList<Conta> lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(lista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Conta> carregar() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            return (ArrayList<Conta>) in.readObject();
        } catch (Exception e) {
            // se não existir arquivo ou houver erro, retorna lista vazia
            return new ArrayList<>();
        }
    }
}
