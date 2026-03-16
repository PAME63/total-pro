/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package total;

/**
 *
 * @author HP
 */
public class Total {

   public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {
        double precio = 10;
        int cantidad = 3;
        double resultado = calcularTotal(precio, cantidad);
        System.out.println("El total de la compra es: " + resultado);
    }
}    