package mx.gdl.unedl.disenopatrones.decorator;

/**
 *
 * @author mefisto
 */
public abstract class CafeDecorador implements ICafe{
    protected final ICafe cafe;
    
    protected CafeDecorador(ICafe cafe) {
        this.cafe = cafe;
    }
}
