package Factura.interfaz;

import Factura.factura.Factura;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        String numPieza, desPieza;
        int cantidad;
        double precio;

        numPieza = JOptionPane.showInputDialog("Ingrese numero de pieza:");
        desPieza = JOptionPane.showInputDialog("Ingrese descripcion:");
        cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad:"));
        precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio:"));

        Factura f1 = new Factura(desPieza, numPieza, cantidad, precio);

        // salida por consola (simple)
        System.out.println("Numero de pieza: " + f1.getNum_pieza());
        System.out.println("Descripcion: " + f1.getDes_pieza());
        System.out.println("Cantidad: " + f1.getCantidad());
        System.out.println("Precio: " + f1.getPrecio());
        System.out.println("Monto total: " + f1.obtenerMontoFactura());
    }
}