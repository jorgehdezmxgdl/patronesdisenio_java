package mx.gdl.unedl.disenopatrones.estructurales.flyweight;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        TipoLetra tl = Texto.get("Arial", 12);
        String texto = "Que lindo soy, que bonito soy";
        for (int i=0; i < texto.length(); i++) {
            tl.mostrar(texto.charAt(i));
        }
    }
}
