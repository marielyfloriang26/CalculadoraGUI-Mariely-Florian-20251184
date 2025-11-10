/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConvertidorGUI;

/**
 *
 * @author Mariely Florian
 */
public class Convertidor {
    
    public double convertirFahrenheitACelsius(double fahrenheit){
        return (fahrenheit - 32) * 5 / 9;
    }
    
    public double convertirCelsiusAFahrenheit(double celsius) {
            return (celsius * 9 / 5) + 32;
    }
}
