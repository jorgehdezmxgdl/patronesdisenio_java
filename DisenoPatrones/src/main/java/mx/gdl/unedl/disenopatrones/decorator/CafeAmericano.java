package mx.gdl.unedl.disenopatrones.decorator;

/**
 *
 * @author mefisto
 */
public class CafeAmericano implements ICafe{

    @Override
    public String getDescripcion() {
        return "Cafe con agua";
    }

    @Override
    public float getPrecio() {
        return 70.0f;
    }
}
