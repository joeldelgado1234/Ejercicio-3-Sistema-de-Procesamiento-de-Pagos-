import java.time.LocalDate;

public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable{
    private String numeroTarjeta;
    private String cvv;
    private LocalDate fechaExpiracion;
    private String titular;
    private boolean identidadVerificada=false;

    public PagoTarjeta(String numeroTarjeta, String cvv, LocalDate fechaExpiracion, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        if(cvv.length()==3 && fechaExpiracion.isAfter(LocalDate.now())){
            System.out.println("Validacion exitosa");
            return true;
        }
        System.out.println("Validacion fallida");
        return false;
    }

    @Override
    public boolean verificarIdentidad(String documentos) {
        System.out.println("Identidad verificada: CI "+documentos);
        identidadVerificada=true;
        return true;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("Metodo de pago seguro");
        return  true;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        if(!identidadVerificada){
            System.out.println("No se puede procesar ágo sin verificar identidad");
            return false;
        }
        System.out.println("Pago procesado: $"+monto+" -Ref: "+referencia);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Tarjeta-xxxx-"+numeroTarjeta.substring(numeroTarjeta.length()-4);
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("Devolucion procesada: $"+monto);
        System.out.println("motivo: "+motivo);
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 30;
    }


}
