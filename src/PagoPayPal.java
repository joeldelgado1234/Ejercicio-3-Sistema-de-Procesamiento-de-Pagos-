public class PagoPayPal implements MetodoPago, Reembolsable{
    private String email;
    private String token;

    public PagoPayPal (String email, String token){
        this.email=email;
        this.token=token;
    }

    @Override
    public boolean validar() {
        if(email.contains("@")){
            System.out.println("Validacion exitosa");
            return true;
        }
        System.out.println("Validacion fallida");
        return false;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Pago procesado: $"+monto+" -Ref: "+referencia);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "PAYPAL-"+email;
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("Devolucion procesada: $"+monto);
        System.out.println("Motivo: "+motivo);
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 30;
    }
}
