/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto4;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Proyecto4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner sc = new  Scanner(System. in);
             System. out.print("Ingrese nota 1:");
            
             double nota1 = sc.nextDouble();
             
             System. out.print("Ingrse nota 2:");
             
             double nota2 = sc.nextDouble();
             
             System.out.print("Ingrese nota 3:");
             
             double nota3 = sc.nextDouble();
             
             // cálculo del promedio
             double resultado = (nota1 +  nota2 +  nota3)
         / 3;
             
        // muestra del resultado
         System.out.println(" El promedio es:" + resultado);
    }
         
         private  static double calcularPromedio(double nota1, double nota2, double nota3){
             
             return (nota1 + nota2 + nota3)/3;
             
                    
    }
    
}
