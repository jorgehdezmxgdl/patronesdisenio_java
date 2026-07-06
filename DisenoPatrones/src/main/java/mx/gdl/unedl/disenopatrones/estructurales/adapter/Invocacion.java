package mx.gdl.unedl.disenopatrones.estructurales.adapter;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        ReproductorCassette rc = new ReproductorCassette();
        AdaptadorCasette ac    = new AdaptadorCasette(rc);
        ac.reproducir("Mana Oye mi amor.mp3");
    }
    
}
