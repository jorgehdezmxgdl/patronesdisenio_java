package mx.gdl.unedl.disenopatrones.estructurales.flyweight;

/**
 *
 * @author mefisto
 */
public class TipoLetra {
    private String fuente;
    private int tamanio;

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    public TipoLetra(String fuente, int tamanio) {
        this.fuente = fuente;
        this.tamanio = tamanio;
    }
   
    public void mostrar(char character) {
        System.out.println(character + " en tipo de letra: " +
                this.fuente + " y tamaño: " + this.tamanio);
    }
   
}
