public abstract class Producto{
    private String codigo;
    private String nombre;
    private double precio;
    private static int contadorProductos = 0;
    
    public Producto(String codigo, String nombre,double precio ){
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        contadorProductos++;
    }
    
    public String getCodigo(){
        return codigo;
    }

    public String getNombre(){
        return nombre;
    }
    public double getPrecio(){
        return precio;
    }

    public static int getContadorProductos(){
        return contadorProductos;
   }

    public void setCodigo (String codigo){
        this.codigo = codigo;
    }
    
    public void setNombre(String nombre){
        if( nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre es requerido.");
        }
        this.nombre = nombre;
    }
    
    public void setPrecio(double precio){
        if(precio < 0){
            throw  new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    protected String getDetalleBase(){
        return  "Codigo: " + this.codigo + ", Nombre: " + nombre + ", Precio";
    }


}