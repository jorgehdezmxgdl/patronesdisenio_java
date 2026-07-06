package mx.gdl.unedl.disenopatrones.factory;

/**
 *
 * @author mefisto
 */
public class CreatorB extends Creator {
    @Override
    public IProducto factoryLlamado() {
        return new ProductoB();
    }    
}
