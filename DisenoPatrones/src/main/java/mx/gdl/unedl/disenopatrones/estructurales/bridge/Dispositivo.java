package mx.gdl.unedl.disenopatrones.estructurales.bridge;

/**
 *
 * @author mefisto
 */
public abstract class Dispositivo {
    protected final IControlRemoto control;
    
    protected Dispositivo(IControlRemoto control) {
        this.control = control;
    }
    
    abstract void operar();
}
