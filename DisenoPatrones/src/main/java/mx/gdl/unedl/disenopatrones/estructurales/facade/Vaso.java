package mx.gdl.unedl.disenopatrones.estructurales.facade;

/**
 *
 * @author mefisto
 */
public class Vaso {
    private int tamanio;
    private String material;

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return "Vaso{" + "tamanio=" + tamanio + ", material=" + material + '}';
    }

    public Vaso(int tamanio, String material) {
        this.tamanio = tamanio;
        this.material = material;
    }
    
}
