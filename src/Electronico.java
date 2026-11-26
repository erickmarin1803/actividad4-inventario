public class Electronico extends Producto {
    private String marca;
    private int mesesGarantia;

    public Electronico(String id, String nombre, double precioBase, int stock, String marca, int mesesGarantia) {
        super(id, nombre, precioBase, stock);
        this.marca = marca;
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecioFinal() {
        double extraGarantia = (mesesGarantia > 12) ? 0.05 : 0.0;
        return getPrecioBase() * (1.16 + extraGarantia);
    }

    @Override
    public String obtenerTipo() {
        return "Electrónico - " + marca + " (" + mesesGarantia + " meses garantía)";
    }
}