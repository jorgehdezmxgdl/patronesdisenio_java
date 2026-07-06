package mx.gdl.unedl.disenopatrones.estructurales.bridge;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        ControlRemotoTv control = new ControlRemotoTv();
        Dispositivo pantalla    = new PantallaSala(control);
        pantalla.operar();
    }
    
}
