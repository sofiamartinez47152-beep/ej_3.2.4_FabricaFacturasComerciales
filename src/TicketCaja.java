public class TicketCaja implements GeneradorFactura {
    @Override
    public void emitirComprobante(double subtotal, double impuestos){
        double total = subtotal + impuestos;
        System.out.println("[TICKET SIMPLIFICADO] Resumen de Caja | Subtotal: $" +subtotal+ " + Impuestos: $" +impuestos+ " = Total: $" +total);
    }
}