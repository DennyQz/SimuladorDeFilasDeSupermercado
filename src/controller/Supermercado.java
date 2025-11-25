/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.Caixa;
import model.Cliente;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author denez
 */
public class Supermercado implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private List<Caixa> caixas = new ArrayList<>();
    private int proximoIdCaixa = 1;
    private int proximoIdCliente = 1;
    private int tempoPorProduto = 5;
    private int numeroDeCaixasIniciais = 4;

    public Supermercado() {
        for (int i = 0; i < numeroDeCaixasIniciais; i++){
         adicionarCaixa();
        }
    }

    public List<Caixa> getCaixas() {
        return caixas;
    }

    public int getTempoPorProduto() {
        return tempoPorProduto;
    }

    public int getNumeroDeCaixasIniciais() {
        return numeroDeCaixasIniciais;
    }

    public void setTempoPorProduto(int tempoPorProduto) {
        this.tempoPorProduto = tempoPorProduto;
    }

   public void setNumeroDeCaixasIniciais(int numeroDeCaixasIniciais) {
        this.numeroDeCaixasIniciais = numeroDeCaixasIniciais;
        caixas.clear(); // Otimização: Limpa explicitamente para liberar memória
        caixas = new ArrayList<>(); // Reatribui para ajudar GC
        proximoIdCaixa = 1;
        for (int i = 0; i < numeroDeCaixasIniciais; i++) {
            adicionarCaixa();
        }
    }
    //Adicionar caixa
   public void adicionarCaixa(){
    caixas.add(new Caixa(proximoIdCaixa++));
   } 
   //Remover Caixa
   public void removerCaixasVazias() {
        caixas.removeIf(Caixa::isVazia);
    }
   //CriarCliente
   public void criarCliente(){
    Cliente cliente = new Cliente(proximoIdCliente++);
    Caixa menorFila = encontrarMenorFila();
    if(menorFila != null) {
        menorFila.adicionarCliente(cliente, tempoPorProduto);
    }
   }
   //Encontrar a menor fila
   private Caixa encontrarMenorFila(){
    if(caixas.isEmpty()) return null;
    Caixa menor = caixas.get(0);
    for(Caixa c : caixas){
     if(c.getNumeroDeClientesPorFila() < menor.getNumeroDeClientesPorFila()){
      menor = c;
     }
    }
   return menor;
   }
   //Tempo de atendimento 
   public void atenderTempo(long t){
    for(Caixa caixa : caixas){
     caixa.atender(t, tempoPorProduto);
    }
   }
   
   public void mostrarFilas(){
    for(Caixa caixa : caixas){
     System.out.println(caixa);
      int pos = 1;
      for (Cliente c : caixa.getFila()){
       String topo = (pos == 1) ? "[Topo,Restante:" + caixa.getTempoRestanteTopo() + "s]": "";      
       System.out.println(" ->" + c + topo);
       pos++;
      }
      System.out.println();
    }
   }
}
