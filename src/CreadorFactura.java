public abstract class CreadorFactura {
    public abstract GeneradorFactura crearGenerador(); //Metodo Fafábrica: Las subclases deciden el formato
    //Metodo que combina la validación interna de los datos monetarios con la creación del objeto
    public void procesarEmision(double subtotal, double impuestos){
        System.out.println("Validando integridad de los datos monetarios...");

        if(subtotal <= 0){
            System.out.println("Error: El subtotal debe ser mayor a cero. Emisión cancelada.");
            return;
        }
        if(impuestos < 0){
            System.out.println("Error: Los impuestos no pueden ser negativos. Emisión cancelada.");
            return;
        }
        GeneradorFactura generador = crearGenerador(); //Pide el generador a la fábrica correspondiente
        generador.emitirComprobante(subtotal, impuestos); //Emite el comprobante aplicando su formato específico
    }
}