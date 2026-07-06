package mx.gdl.unedl.disenopatrones.prototipo;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        Figura original = new Figura("circulo", 100);
        Figura copia    = original.clone();
        System.out.println("Original: " + original);
        System.out.println("Copia: "+ copia);
        
        copia.setArea(500);
        
        System.out.println("Original: " + original);
        System.out.println("Copia: "+ copia);
        
    }
    
}
