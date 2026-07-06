package mx.gdl.unedl.disenopatrones.factory;

/**
 *
 * @author mefisto
 */
public class ProductoB implements IProducto{
    @Override
    public void usa() {
        System.out.println("Estoy usando elementos de Producto B");
    }  
}
