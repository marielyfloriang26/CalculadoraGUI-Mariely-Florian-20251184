/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoraguii;

/**
 *
 * @author Mariely Florian
 */
public class CalculadoraGuii {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        calculadora cal = new calculadora();
        Double resultado = cal.sumar(3.5, 6.5);
       
        
        
         // Métodos con 2 parámetros
        System.out.println("Suma (2): " + cal.sumar(5.0, 3.0));
        System.out.println("Resta (2): " + cal.restar(10.0, 4.0));
        System.out.println("Multiplicación (2): " + cal.multiplicar(6.0, 2.0));
        System.out.println("División (2): " + cal.dividir(8.0, 2.0));

    }
}
    

