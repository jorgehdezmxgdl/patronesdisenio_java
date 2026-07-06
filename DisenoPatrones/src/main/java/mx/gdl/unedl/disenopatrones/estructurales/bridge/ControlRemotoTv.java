package mx.gdl.unedl.disenopatrones.estructurales.bridge;

/**
 *
 * @author mefisto
 */
public class ControlRemotoTv implements IControlRemoto{

    @Override
    public void encender() {
        System.out.println("Encendiendo la TV");
    }

    @Override
    public void apagar() {
        System.out.println("Apagando la TV");
    }
    
}
