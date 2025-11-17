public class ProductoNacional extends Producto{

    public ProductoNacional(String codigo,String nombre,double precio){
        super(codigo, nombre, precio);
    }

    @Override
    public double calcularPrecioFinal(){
        return getPrecio()*1.12;
    }

}
