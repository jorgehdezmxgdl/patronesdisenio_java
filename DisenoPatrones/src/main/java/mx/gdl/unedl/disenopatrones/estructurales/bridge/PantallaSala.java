package mx.gdl.unedl.disenopatrones.estructurales.bridge;

/**
 *
 * @author mefisto
 */
public class PantallaSala extends Dispositivo {

    public PantallaSala(IControlRemoto control) {
        super(control);
    }
    
    @Override
    public void operar() { 
        try {
            System.out.println("Tomo el control remoto y");
            control.encender();
            System.out.println("Estamos viendo nuestro programa favorito");
            Thread.sleep(500);
            control.apagar();
            System.out.println("Nos vamos a cenar!");
        } catch (InterruptedException ex) {
            System.getLogger(PantallaSala.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
