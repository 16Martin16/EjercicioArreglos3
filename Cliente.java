public class Cliente {
    private String nombre;
    private String tipoCliente;
    private double totalCompra;

    public Cliente(String nombre, String tipoCliente, double totalCompra) {
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.totalCompra = totalCompra;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

    public double getTotalCompra() { return totalCompra; }
    public void setTotalCompra(double totalCompra) { this.totalCompra = totalCompra; }

    public double calcularDescuento() {
        if (tipoCliente.equalsIgnoreCase("premium")) {
            return totalCompra * 0.20;
        } else if (tipoCliente.equalsIgnoreCase("estándar") || tipoCliente.equalsIgnoreCase("estandar")) {
            return totalCompra * 0.10;
        }
        return 0;
    }

    public void mostrarResumen() {
        double montoFinal = totalCompra - calcularDescuento();
        System.out.println("Cliente: " + nombre + " (" + tipoCliente + ")");
        System.out.println("Compra: $" + totalCompra + " Total a pagar: $" + montoFinal);
    }
}