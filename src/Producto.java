public class Producto implements Pagable, Serializable {

    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return this.precio * this.cantidad;
    }

    @Override
    public double calcularPagar() {
        return calcularTotal();
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double total = this.calcularTotal();
        return total - (total * porcentaje / 100);
    }

    @Override
    public String descripcion() {
        return String.format(
                "Producto: %s | Precio: $%.2f | Cantidad: %d | Total con descuento: $%.2f",
                this.nombre,
                this.precio,
                this.cantidad,
                this.aplicarDescuento(10)
        );
    }

    @Override
    public String serializar() {
        return String.format(
                "{tipo:'Producto', nombre:'%s', precio:%.2f, cantidad:%d, total:%.2f}",
                this.nombre,
                this.precio,
                this.cantidad,
                this.calcularTotal()
        );
    }

    @Override
    public String toString() {
        return this.descripcion();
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
}