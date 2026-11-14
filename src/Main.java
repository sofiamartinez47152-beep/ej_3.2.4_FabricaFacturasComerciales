public class Main {
    public static void main(String[] args) {
        System.out.println("\nEmitiendo Factura Estándar PDF...");
        CreadorFactura emisorPDF = new CreadorPDF();
        emisorPDF.procesarEmision(1500.0, 315.0);

        System.out.println("\nEmitiendo Ticket Simplificado de Caja...");
        CreadorFactura emisorTicket = new CreadorTicket();
        emisorTicket.procesarEmision(450.0, 94.5);

        System.out.println("\nPrueba con datos monetarios inválidos (Subtotal negativo)...");
        emisorPDF.procesarEmision(-100.0, 20.0);
    }
}