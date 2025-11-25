/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.Supermercado;
import java.util.Random;
import persistencia.Persistencia;
import java.util.Scanner;

/**
 *
 * @author denez
 */
public class Menu {
    private Supermercado supermercado;
    private Persistencia persistencia = new Persistencia();
    private Scanner scanner = new Scanner(System.in);
    
    public void iniciar(){
     supermercado = persistencia.carregar();
     if(supermercado == null){
      supermercado = new Supermercado();
     }
     System.out.println("Escolha o modo: 1-Manual | 2-Automático");
     int modo = scanner.nextInt();
     
     if(modo ==  1){
      modoManual();
     } else if(modo == 2){
      modoAutomatico();
     }
     persistencia.salvar(supermercado);
    }
    private void modoManual(){
     System.out.print("Tempo por produto (default 5): ");
     int tempo = scanner.nextInt();
     if(tempo > 0) supermercado.setTempoPorProduto(tempo);
     
     System.out.print("Numero inicial de caixas (default 4): ");
     int caixas = scanner.nextInt();
     if(caixas > 0) supermercado.setNumeroDeCaixasIniciais(caixas);
     
      while(true){
          System.out.println("\nMenu Manual:");
          System.out.println("1.Mostrar filas");
          System.out.println("2.Criar Cliente");
          System.out.println("3.Adicionar Caixa");
          System.out.println("4.Retirar caixas vazias");
          System.out.println("5.Atender T tempo");
          System.out.println("0.Sair");
          int op = scanner.nextInt();
          
          if(op == 0) break;
          switch (op){
              case 1 -> supermercado.mostrarFilas();
              case 2 -> supermercado.criarCliente();
              case 3 -> supermercado.adicionarCaixa();
              case 4 -> supermercado.removerCaixasVazias();
              case 5 -> {
                  System.out.print("Tempo T: ");
                  long t = scanner.nextLong();
                  supermercado.atenderTempo(t);
             }
          }
      }
    }
      private void modoAutomatico(){
       System.out.print("Tempo por produto (default 5): ");
       int tempo = scanner.nextInt();
       if(tempo > 0) supermercado.setTempoPorProduto(tempo);
       
       System.out.print("Numero inicial de caixas (defautlt 4)");
       int caixas = scanner.nextInt();
       if(caixas > 0) supermercado.setNumeroDeCaixasIniciais(caixas);
       
       System.out.print("Intervalo maximo entre Clientes (default 15): ");
       int intervaloMax = scanner.nextInt();
       if(intervaloMax <= 0) intervaloMax = 15;
       
      Random random = new Random();
    int iteracoes = 0;
    int limiteIteracoes = 10000; // Otimização: Limite para prevenir loops infinitos consumindo memória
    while (iteracoes < limiteIteracoes) {
        supermercado.mostrarFilas();
        int x = random.nextInt(intervaloMax) + 1;
        supermercado.criarCliente();
        supermercado.atenderTempo(x);

        System.out.println("Pressione Enter para proximo passo ou 's' para sair.");
        String input = scanner.nextLine();
        if (input.equalsIgnoreCase("s")) break;
        iteracoes++;
    }
    if (iteracoes >= limiteIteracoes) {
        System.out.println("Limite de iteracoes atingido para prevenir sobrecarga.");
    }
    }    
}
