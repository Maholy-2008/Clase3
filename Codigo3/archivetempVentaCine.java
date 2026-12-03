import java.util.Scanner;

public class VentaCine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de entradas: ");
        int entradas = sc.nextInt();

        System.out.print("Precio de cada entrada: ");
        double precio = sc.nextDouble();

        double subtotal = CineUtil.calcularSubtotal(entradas, precio);
        double descuento = CineUtil.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = CineUtil.calcularPuntos(total);

        System.out.println();
        CineUtil.mostrarTitulo();
        CineUtil.mostrarTicket(nombre, subtotal, descuento, total, puntos);

        sc.close();
    }
}
