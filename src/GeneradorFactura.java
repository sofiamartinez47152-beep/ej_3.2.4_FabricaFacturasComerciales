public interface GeneradorFactura {
    void emitirComprobante(double subtotal, double impuestos); //Contrato común para emitir comprobantes
}