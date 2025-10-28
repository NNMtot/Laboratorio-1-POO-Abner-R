import java.util.Date;
import java.text.SimpleDateFormat; 
import java.text.ParseException; 

public class ProductoAlimenticio extends Producto {
    private String fechacaducidad;

    public ProductoAlimenticio(String codigo, String nombre, double precio, String fechacaducidad) {
        super(codigo, nombre, precio); 
        this.fechacaducidad = fechacaducidad;
    }

    public String getFechaCaducidad() {
        return fechacaducidad;
    }

    public void setFechaCaducidad(String fechacaducidad) {
        if (fechacaducidad != null && !fechacaducidad.trim().isEmpty()) {
            System.out.println("La fecha de caducidad no puede estar vacía.");
        } else {
            this.fechacaducidad = fechacaducidad;
        }
    }

    public void verificarFecha() throws InventarioException {
        Date fechaActual = new Date();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("2024-10-20"); // Define el formato de fecha para comparar
        try {
            Date fechaDate = formatoFecha.parse(this.fechacaducidad);
            if (fechaDate.before(fechaActual)) {
                throw new InventarioException("El producto ha caducado.");
            } else {
                System.out.println("El producto está vigente.");
            }
        } catch (ParseException e) {
            System.err.println("Error al parsear la fecha de caducidad: " + e.getMessage());
            throw new InventarioException("Formato de fecha de caducidad incorrecto.");
        }
    }
}

class InventarioException extends Exception {
    public InventarioException(String message) {
        super(message);
    }
}

