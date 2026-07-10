package mx.gdl.unedl.disenopatrones.estructurales.facade;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
       Licuadora licuadora_patito = new Licuadora("patito", "T67A");
       licuadora_patito.moler();
       Licuadora licuadora_acme   = new Licuadora("acme", "MMX01");
       licuadora_acme.moler();
    }
    
}
