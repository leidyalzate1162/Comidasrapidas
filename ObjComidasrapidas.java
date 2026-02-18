public class ObjComidasrapidas {
    private int Tipo;
    private int Tamaño;
    private int Cantidad;
    private Double PrecioUnidad;
    private Double TotalPagar;
    private String Descripcion;
    private String Notas;
    //constructores
    public ObjComidasrapidas() {
    }
    public ObjComidasrapidas(int tipo, int tamaño, int cantidad, Double precioUnidad, Double totalPagar,
            String descripcion, String notas) {
        Tipo = tipo;
        Tamaño = tamaño;
        Cantidad = cantidad;
        PrecioUnidad = precioUnidad;
        TotalPagar = totalPagar;
        Descripcion = descripcion;
        Notas = notas;
    }
    public int getTipo() {
        return Tipo;
    }
    public void setTipo(int tipo) {
        Tipo = tipo;
    }
    public int getTamaño() {
        return Tamaño;
    }
    public void setTamaño(int tamaño) {
        Tamaño = tamaño;
    }
    public int getCantidad() {
        return Cantidad;
    }
    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }
    public Double getPrecioUnidad() {
        return PrecioUnidad;
    }
    public void setPrecioUnidad(Double precioUnidad) {
        PrecioUnidad = precioUnidad;
    }
    public Double getTotalPagar() {
        return TotalPagar;
    }
    public void setTotalPagar(Double totalPagar) {
        TotalPagar = totalPagar;
    }
   
    
    

    
    
}
