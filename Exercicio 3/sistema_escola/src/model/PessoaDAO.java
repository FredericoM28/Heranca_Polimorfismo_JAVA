package model;
import java.io.*;
import java.util.ArrayList;

public class PessoaDAO {
    private static final String FILE_NAME = "pessoas.dat";

    public static void salvar(ArrayList<Pessoa> lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(lista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Pessoa> carregar() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Pessoa>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
