public class Alimento extends Producto implements Perecedero {
    private int diasCaducidad;
    private boolean requiereRefrigeracion;

    public Alimento(String id, String nombre, double precioBase, int stock, int diasCaducidad, boolean requiereRefrigeracion) {
        super(id, nombre, precioBase, stock);
        this.diasCaducidad = diasCaducidad;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public double calcularPrecioFinal() {
        double precio = getPrecioBase();
        if (!estaVencido() && diasCaducidad <= 3) {
            precio *= 0.80;
        }
        return precio;
    }

    @Override
    public String obtenerTipo() {
        String conservacion = requiereRefrigeracion ? "Refrigerado" : "Ambiente";
        return "Alimento - " + conservacion;
    }

    @Override
    public boolean estaVencido() {
        return diasCaducidad <= 0;
    }

    @Override
    public int diasRestantes() {
        return Math.max(0, diasCaducidad);
    }
}