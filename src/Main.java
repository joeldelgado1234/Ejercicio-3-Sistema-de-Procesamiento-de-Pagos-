import java.time.LocalDate;
import java.time.LocalTime;
public class Main {
    public static void main(String[] args) {

        double totalProcesado=0;
        double totalDevuelto=0;

        System.out.println("=== PROCESAMIENTO DE PAGOS ===");

        System.out.println("--- Pago con tarjeta de credito ---");
        PagoTarjeta tarjeta=new PagoTarjeta("12354678", "123", LocalDate.of(2030, 5, 20), "Joel Delgado");

        if(tarjeta.validar()){
            tarjeta.verificarIdentidad("172745655");
            tarjeta.esSeguro();
            tarjeta.procesarPago(250, "TXN-001");
            System.out.println("Comprobante: "+tarjeta.generarComprobante());
            totalProcesado+=250;
        }

        System.out.println("--- Pago con PayPal ---");
        PagoPayPal paypal = new PagoPayPal("joe@gmail.com", "TOKEN123");
        if(paypal.validar()){
            paypal.procesarPago(180, "TXN-002");
            System.out.println("Comprobante: "+paypal.generarComprobante());
            totalProcesado+=180;
        }
        System.out.println("--- Pago con transferencia ---");
        PagoTransferencia transferencia = new PagoTransferencia("123456789", "Pichincha", "JoelDelgado");
        if (transferencia.validar()) {
            transferencia.verificarIdentidad("0987654321");
            transferencia.esSeguro();
            transferencia.procesarPago(500, "TXN-003");
            System.out.println("Comprobante: " + transferencia.generarComprobante() + "-TXN-003\n");
            totalProcesado += 500;
        }

        System.out.println("=== PROCESAMIENTO DE DEVOLUCIONES ===\n");

        System.out.println("--- Devolución Tarjeta ---");
        tarjeta.procesarDevolucion(50, "Producto defectuoso");
        System.out.println("Días permitidos: " + tarjeta.diasParaDevolucion() + " días\n");
        totalDevuelto += 50;

        System.out.println("--- Devolución Transferencia ---");
        System.out.println("✗ Este método de pago no permite devoluciones\n");

        System.out.println("TOTAL PROCESADO: $" + totalProcesado);
        System.out.println("TOTAL DEVUELTO: $" + totalDevuelto);
        System.out.println("NETO: $" + (totalProcesado - totalDevuelto));
    }
}