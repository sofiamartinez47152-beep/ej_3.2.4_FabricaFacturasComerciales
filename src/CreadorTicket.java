public class CreadorTicket extends CreadorFactura {
    @Override
    public GeneradorFactura crearGenerador(){
        return new TicketCaja(); //Fábrica especializada en generador de Ticket de caja
    }
}