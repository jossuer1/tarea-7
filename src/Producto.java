public abstract class Producto {
    private String codigo;
    private String nombre;
    private  Double precio;

    public Producto(String codigo, String nombre , double precio){
        if  (codigo == null || codigo.trim().isEmpty() ){
            throw new IllegalArgumentException("El Codigo no puede estar vacío");

        }
        if (nombre == null || nombre.trim().isEmpty() ){
            throw new IllegalArgumentException("El Nombre no puede estar vacío");
        }
        if (precio < 0 ){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }
    public double getPrecio() {
        return precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double calcularPrecioFinal();
}
