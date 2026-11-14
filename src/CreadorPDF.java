public class CreadorPDF extends CreadorFactura {
    @Override
    public GeneradorFactura crearGenerador(){
        return new FacturaPDF(); //Fábrica especializada en generador de Factura PDF
    }
}