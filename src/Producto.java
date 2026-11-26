public abstract class Producto {
    private String id;
    private String nombre;
    private double precioBase;
    private int stock;

    public Producto(String id, String nombre, double precioBase, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public abstract double calcularPrecioFinal();

    public abstract String obtenerTipo();

    public void mostrarDetalle() {
        System.out.printf("[%s] ID: %s | Producto: %s | Stock: %d | Precio base: $%.2f | Precio final: $%.2f%n",
                obtenerTipo(), id, nombre, stock, precioBase, calcularPrecioFinal());
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}