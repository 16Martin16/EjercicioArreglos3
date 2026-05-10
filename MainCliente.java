import java.util.Scanner;

public class MainCliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cuántos clientes quiere ingresar por el cierre del día?: ");
        int cantidad = Integer.parseInt(sc.nextLine());

        Cliente[] registros = new Cliente[cantidad];

        System.out.println("\nRegistro de los clientes");
        for (int i = 0; i < registros.length; i++) {
            System.out.print("Nombre del cliente: ");
            String nombre = sc.nextLine();
            System.out.print("Tipo (estándar o premium): ");
            String tipo = sc.nextLine();
            System.out.print("Total de la compra: ");
            double total = Double.parseDouble(sc.nextLine());

            registros[i] = new Cliente(nombre, tipo, total);
        }

        System.out.println("\nResumen de ventas");
        for (int i = 0; i < registros.length; i++) {
            registros[i].mostrarResumen();
        }
    }
}