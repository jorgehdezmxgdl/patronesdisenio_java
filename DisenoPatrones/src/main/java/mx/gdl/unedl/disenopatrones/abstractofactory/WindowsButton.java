package mx.gdl.unedl.disenopatrones.abstractofactory;

/**
 *
 * @author mefisto
 */
public class WindowsButton implements IComponente{
    
    @Override
    public void paint(){
        System.out.println("Crear boton estilo Windows");    
    }
}
