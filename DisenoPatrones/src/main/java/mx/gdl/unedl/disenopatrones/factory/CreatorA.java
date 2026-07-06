package mx.gdl.unedl.disenopatrones.factory;

/**
 *
 * @author mefisto
 */
public class CreatorA extends Creator{
    public IProducto factoryLlamado() {
        return new ProductoA();
    }      
}
