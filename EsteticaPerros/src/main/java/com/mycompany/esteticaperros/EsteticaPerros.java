/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.esteticaperros;
import java.util.ArrayList;

/**
 *
 * @author PILARES
 */
public class EsteticaPerros {

    public static void main(String[] args) {
        //Creaion del arreglo dinámico 
          ArrayList<RecibeMascota> ListaEstetica= new ArrayList<>();
        
          //Instanciar el objeto con la clase RecibeMascota
          RecibeMascota perro1=new RecibeMascota("Kipper","Husky", "grande", "Gabriela Reyna",10);  //Si vamos a poner en los paréntesis los atributos debemos hacer el método constructor
          RecibeMascota perro2=new RecibeMascota("Lobo","Husky", "grande", "Andrea Martínez",13);  //Si vamos a poner en los paréntesis los atributos debemos hacer el método constructor
          
          //Agregar mi objeto a mi arreglo dinámico
         
          ListaEstetica.add(perro1);
          ListaEstetica.add(perro2);
          
          //Tamaño del arreglo en una impresión a pantalla
          System.out.println("Perros actuales en la estetica: "+ListaEstetica.size());
          
    }
}
