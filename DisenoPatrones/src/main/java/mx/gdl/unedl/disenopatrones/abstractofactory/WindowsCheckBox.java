package mx.gdl.unedl.disenopatrones.abstractofactory;

/**
 *
 * @author mefisto
 */
public class WindowsCheckBox implements IComponente {
    @Override
    public void paint() {
        System.out.println("Dibuja un checkbox al estilo Windows"); 
    }
}
