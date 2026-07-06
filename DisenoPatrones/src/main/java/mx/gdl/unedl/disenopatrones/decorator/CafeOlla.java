package mx.gdl.unedl.disenopatrones.decorator;

/**
 *
 * @author mefisto
 */
public class CafeOlla extends CafeDecorador {

    public CafeOlla(ICafe cafe) {
        super(cafe);
    }

    @Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", con piloncillo y canela"; 
    }

    @Override
    public float getPrecio() {
        return cafe.getPrecio() + 25.0f;
    }
    
}
