package mx.gdl.unedl.disenopatrones.factory;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    
    public static void main(String[] args) {
        Creator creator = new CreatorA();
        IProducto producto = creator.factoryLlamado();
        producto.usa();
        
        creator  = new CreatorB();
        producto = creator.factoryLlamado();
        producto.usa();
    }
    
}
