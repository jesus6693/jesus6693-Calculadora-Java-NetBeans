/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author User
 */
public class operaciones {
    public int suma(int a, int b){
        int resultado=a+b;
        
        return resultado;
        
    }
    
    public int resta(int a, int b){
        int resultado=a-b;
        
        return resultado;
        
    }
    
    public int multiplicacion(int a, int b){
        int resultado=a*b;
        
        return resultado;
        
    }
    
     public double division(int a, int b){
        double resultado=a/b;
        
        return resultado;
        
     }
     
     public double seno(int a, int b){
        double resultado = Math.sin(Math.toRadians(a + b));
        
        return resultado;
        
     }
     
      public double coseno(int a, int b){
        double resultado = Math.cos(Math.toRadians(a + b));
        
        return resultado;
      
      }
      
       public double tangente(int a, int b){
        double resultado = Math.tan(Math.toRadians(a + b));
        
        return resultado;
        
       }
       
       public double raiz(int a, int b) {
           int suma = a + b;
           if (suma < 0) {
               System.out.println("Error: No se puede sacar raíz de un número negativo");
               return -1.0;
        }
           double resultado = Math.sqrt(suma);
           return resultado;
        
       }
       
       public double logaritmo(int a, int b) {
           int suma = a + b;
           if (suma <= 0) {
               System.out.println("Error: El logaritmo solo se calcula para números positivos mayores a cero");
               return -1.0;
    }
           double resultado = Math.log10(suma);
           return resultado;
        
       }
}
