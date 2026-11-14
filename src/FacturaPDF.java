public class FacturaPDF implements GeneradorFactura {
    @Override
    public void emitirComprobante(double subtotal, double impuestos){
        double total = subtotal + impuestos;
        System.out.println("[FACTURA PDF] Detalle formal | Subtotal: $" +subtotal+ " | Impuestos: $" +impuestos+ " | Total a Pagar: $" +total);
    }
}