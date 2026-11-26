import java.util.ArrayList;
import java.util.List;

public class Main {

    public static double calcularValorTotal(List<Producto> inventario) {
        double total = 0.0;
        for (Producto item : inventario) {
            total += item.calcularPrecioFinal() * item.getStock();
        }
        return total;
    }

    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        Producto p1 = new Electronico("ELE-001", "Laptop 15 Pulgadas", 12500.00, 3, "Lenovo", 24);
        Producto p2 = new Alimento("ALI-001", "Leche Entera 1L", 28.00, 20, 2, true);
        Producto p3 = new Ropa("ROP-001", "Camiseta Polo", 320.00, 12, "M", "Algodón");
        Producto p4 = new Alimento("ALI-002", "Yogurt Natural", 18.00, 10, 0, true);

        inventario.add(p1);
        inventario.add(p2);
        inventario.add(p3);
        inventario.add(p4);

        System.out.println("==========================================================");
        System.out.println("   SISTEMA DE GESTION DE INVENTARIOS - PRUEBA POLIMORFISMO");
        System.out.println("==========================================================");

        for (Producto producto : inventario) {
            producto.mostrarDetalle();

            if (producto instanceof Perecedero) {
                Perecedero perecedero = (Perecedero) producto;
                System.out.println("   -> Control perecedero | Vencido: " + perecedero.estaVencido()
                        + " | Días restantes: " + perecedero.diasRestantes());
            }
        }

        System.out.println("----------------------------------------------------------");
        System.out.printf("Valor total estimado del inventario: $%.2f%n", calcularValorTotal(inventario));
    }
}