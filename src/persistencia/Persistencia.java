/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import controller.Supermercado;
import java.io.*;

/**
 *
 * @author denez
 */
public class Persistencia {

    private static final String ARQUIVO = "supermercado.dat";
    private static final long TAMANHO_MAX_ARQUIVO = 1024 * 1024;

    
  public void salvar(Supermercado supermercado) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(supermercado);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
    public Supermercado carregar() {
        File file = new File(ARQUIVO);
        if (!file.exists()) {
            return null;
        }
        if (file.length() > TAMANHO_MAX_ARQUIVO) { // Otimização: Ignora arquivos muito grandes para evitar OOM
            System.out.println("Arquivo de persistência muito grande! Criando novo estado.");
            file.delete(); // Deleta para evitar problemas futuros
            return null;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (Supermercado) ois.readObject();
        } catch (Throwable e) { // Catch amplo para OOM ou outros erros
            System.out.println("Erro ao carregar persistência: " + e.getMessage() + ". Criando novo estado.");
            file.delete();
            return null;
        }
    }  
}
