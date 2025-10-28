public class ProductoElectronico extends Producto{
    private int meses;
    public ProductoElectronico(String codigo, String nombre, double precio, int meses ){
        super(codigo, nombre, precio); 
        this.meses = meses;
    }

    public int getMeses(){
        return meses;
    }
    public void setMeses(int meses){
        if(meses < 0){
            throw new IllegalArgumentException("Error: mes debe ser un entero positivo");
        }
        this.meses = meses;
    }
}
