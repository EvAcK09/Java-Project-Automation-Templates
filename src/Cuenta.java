public class Cuenta {
    // Encapsulamiento: protected permite acceso solo a subclases
    protected double montoActual;

    // Constructor que recibe el monto inicial
    public Cuenta(double apertura) {
        this.montoActual = apertura;
    }

    // Método común de depósito
    public void depositar(double cantidad) {
        this.montoActual += cantidad;
        System.out.println("Depósito de " + cantidad + " realizado. Nuevo saldo: " + this.montoActual);
    }
    
    // Método de utilidad para obtener el saldo (retorno de valor)
    public double getMontoActual() {
        return montoActual;
    }
}