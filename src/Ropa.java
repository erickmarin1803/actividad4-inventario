public class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String id, String nombre, double precioBase, int stock, String talla, String material) {
        super(id, nombre, precioBase, stock);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.16;
    }

    @Override
    public String obtenerTipo() {
        return "Ropa - Talla " + talla + " (" + material + ")";
    }
}