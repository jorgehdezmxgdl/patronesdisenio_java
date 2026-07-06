package mx.gdl.unedl.disenopatrones.prototipo;

/**
 *
 * @author mefisto
 */
public class Figura implements Cloneable{
    private String tipo;
    private int    area;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) {
        this.area = area;
    }

    public Figura(String tipo, int area) {
        this.tipo = tipo;
        this.area = area;
    }
    
    @Override
    protected Figura clone() {
        try {
            return (Figura)super.clone();
        } catch (CloneNotSupportedException ex) {
           return new Figura("",0);
        }
    }

    @Override
    public String toString() {
        return "Figura{" + "tipo=" + tipo + ", area=" + area + '}';
    }
    
    
}
