/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tipoedad3;

/**
 * @author juanse
 * fecha: viernes 05 de septiembre de 2025
 * Requerimiento: Solicitar la edad y determinar si es mayor o menor de edad
 */
import javax.swing.JOptionPane;
public class TipoEdad3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // ENTRADA
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese una edad"));
        // PROCESO Y SALIDA
        if (edad >= 18) {
            JOptionPane.showMessageDialog(null, "La persona es mayor de edad");
        } else {
            JOptionPane.showMessageDialog(null, "La persona es menor de edad");
        }
    }
}
