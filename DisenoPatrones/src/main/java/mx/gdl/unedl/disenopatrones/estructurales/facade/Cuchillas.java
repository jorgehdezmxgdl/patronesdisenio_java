package mx.gdl.unedl.disenopatrones.estructurales.facade;

/**
 *
 * @author mefisto
 */
public class Cuchillas {
    private int numeroCuchillas;
    private int filo;

    public int getNumeroCuchillas() {
        return numeroCuchillas;
    }

    public void setNumeroCuchillas(int numeroCuchillas) {
        this.numeroCuchillas = numeroCuchillas;
    }

    public int getFilo() {
        return filo;
    }

    public void setFilo(int filo) {
        this.filo = filo;
    }

    @Override
    public String toString() {
        return "Cuchillas{" + "numeroCuchillas=" + numeroCuchillas + ", filo=" + filo + '}';
    }

    public Cuchillas(int numeroCuchillas, int filo) {
        this.numeroCuchillas = numeroCuchillas;
        this.filo = filo;
    }
    
    public int potencia() {
        return this.numeroCuchillas * this.filo;
    }
    
    
}
