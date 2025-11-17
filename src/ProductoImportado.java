public class ProductoImportado extends Producto{

    public ProductoImportado(String codigo,String nombre,double precio){
        super(codigo, nombre, precio);
    }
    @Override
    public double calcularPrecioFinal() {
        return getPrecio() * 1.05;
    }

}
