/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Queue;

/**
 *
 * @author denez
 */
public class Caixa implements Serializable {
    private static final long serialVersionUID = 1l;
    //Atributos
    private int id;
    private Queue<Cliente> fila = new ArrayDeque<>();
    private int clientesAtendidos = 0;
    private long tempoTotalDeAtendimento = 0;
    private double tempoMedioDeAtendimento = 0.0;
    private long tempoRestanteTopo = 0;
    private static final int LIMITE_FILA = 1000;
    //-----------------------------------
   
    //Construtor
    public Caixa(int id) {
        this.id = id;
    }
    
    //Getters e setters
     public int getId() {
        return id;
    }

    public Queue<Cliente> getFila() {
        return fila;
    }

    public int getClientesAtendidos() {
        return clientesAtendidos;
    }

    public long getTempoTotalDeAtendimento() {
        return tempoTotalDeAtendimento;
    }

    public double getTempoMedioDeAtendimento() {
        return tempoMedioDeAtendimento;
    }

    public long getTempoRestanteTopo() {
        return tempoRestanteTopo;
    }
    public int getNumeroDeClientesPorFila(){
     return fila.size();
     }
    //Verificação de caixa vazio
     public boolean isVazia(){
     return fila.isEmpty();
     } 
     //Adicionar Cliente
     public void adicionarCliente(Cliente cliente, int tempoPorProduto) {
        if (fila.size() >= LIMITE_FILA) {
            System.out.println("Fila da Caixa " + id + " cheia! Cliente não adicionado.");
            return;
        }
        fila.add(cliente);
        if (fila.size() == 1) {
            tempoRestanteTopo = (long) cliente.getNumeroDeProdutos() * tempoPorProduto;
        }
    }
     //Atender Cliente
     public void atender(long t, int tempoPorProduto){
      if(fila.isEmpty()) return;
      if(t < tempoRestanteTopo){
       tempoTotalDeAtendimento += t;
       tempoRestanteTopo -= t;
      } else if (t == tempoRestanteTopo){
       Cliente atendido = fila.poll();
       clientesAtendidos++;
       tempoTotalDeAtendimento += tempoRestanteTopo;
       if(clientesAtendidos> 0){
        tempoMedioDeAtendimento= (double)tempoTotalDeAtendimento/clientesAtendidos;
        }
        tempoRestanteTopo = fila.isEmpty()? 0 : (long) fila.peek().getNumeroDeProdutos() * tempoPorProduto;
      } else{
       long tempoAtual = tempoRestanteTopo;
       atender(tempoAtual,tempoPorProduto);
       atender(t-tempoAtual,tempoPorProduto);
      } 
     }

    @Override
    public String toString() {
      return "Caixa " + id + " (Fila: " + getNumeroDeClientesPorFila() + " | Atendidos: " + clientesAtendidos +
               " | Total: " + tempoTotalDeAtendimento + "s | Média: " + String.format("%.2f", tempoMedioDeAtendimento) + "s)";
    }
}
