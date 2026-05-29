public class Producto implements Pagable,Serializable {

    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }


    public double cacularTotal() {
        return this.precio * (double) this.cantidad;
    }


    @Override
    public double calcularPagar() {
        return this.precio * (double) this.cantidad;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double total = this.cacularTotal();
        return total- (total*porcentaje);
    }

    @Override
    public String descripcion() {
        return String.format("Producto: %s | Precio: $.2f | Cantidad: %d | Total Descuento: $.2f",this.nombre ,this.precio,this.cantidad,this.aplicarDescuento(10));
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String toString(){
        return this.descripcion();
    }

    @Override
    public String serializar() {
        return "";
    }
}