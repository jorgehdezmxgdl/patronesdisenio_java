package mx.gdl.unedl.disenopatrones.singleton;

import java.util.StringTokenizer;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println("Somos iguales s1 = s2?" + (s1 == s2));
        
        StringTokenizer st1 = new StringTokenizer("");
        StringTokenizer st2 = new StringTokenizer("");
        System.out.println("Somos iguales st1 = st2?" + (st1 == st2));
        
        s1.muestraMensaje();
        s2.muestraMensaje();
    }
    
}
