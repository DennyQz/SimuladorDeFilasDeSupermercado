/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.io.Serializable;
import java.util.Random;

/**
 *
 * @author denez
 */
public class Cliente implements Serializable{
    private static final long serialVersionUID = 1;
    private int id;
    private int numeroDeProdutos;
    
   
    

    public Cliente(int id) {
        this.id = id;
        this.numeroDeProdutos = new Random().nextInt(119)+2;
    }

    public int getId() {
        return id;
    }

    public int getNumeroDeProdutos() {
        return numeroDeProdutos;
    }

    @Override
    public String toString() {
        return "Cliente" + id + "(" + numeroDeProdutos + ")"; 
    }   
}
