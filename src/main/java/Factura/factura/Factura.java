package Factura.factura;

public class Factura {
    private String des_pieza, num_pieza;
    private int cantidad;
    private double precio;

    public Factura(String des_pieza, String num_pieza, int cantidad, double precio) {
        this.des_pieza = des_pieza;
        this.num_pieza = num_pieza;
        setCantidad(cantidad);
        setPrecio(precio);
    }

    public String getDes_pieza() {
        return des_pieza;
    }

    public void setDes_pieza(String des_pieza) {
        this.des_pieza = des_pieza;
    }

    public String getNum_pieza() {
        return num_pieza;
    }

    public void setNum_pieza(String num_pieza) {
        this.num_pieza = num_pieza;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad > 0) {
            this.cantidad = cantidad;
        } else {
            this.cantidad = 0;
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            this.precio = 0.0;
        }
    }

    public double obtenerMontoFactura() {
        return cantidad * precio;
    }
}