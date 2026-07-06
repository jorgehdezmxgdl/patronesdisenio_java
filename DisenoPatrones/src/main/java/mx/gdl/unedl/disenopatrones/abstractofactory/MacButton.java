package mx.gdl.unedl.disenopatrones.abstractofactory;

/**
 *
 * @author mefisto
 */
public class MacButton implements IComponente {
    
    @Override
    public void paint() {
        System.out.println("Creando un boton estilo Mac OS"); 
    }
}
