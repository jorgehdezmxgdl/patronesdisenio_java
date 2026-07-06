package mx.gdl.unedl.disenopatrones.builder;

/**
 *
 * @author mefisto
 */
public class Pizza {
    private String masa;
    private String marca;
    private String salsa;
    private String queso;
    private String relleno;

    public String getMasa() {
        return masa;
    }

    public void setMasa(String masa) {
        this.masa = masa;
    }

    
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getSalsa() {
        return salsa;
    }

    public void setSalsa(String salsa) {
        this.salsa = salsa;
    }

    public String getQueso() {
        return queso;
    }

    public void setQueso(String queso) {
        this.queso = queso;
    }

    public String getRelleno() {
        return relleno;
    }

    public void setRelleno(String relleno) {
        this.relleno = relleno;
    }

    @Override
    public String toString() {
        return "Pizza{" + "masa=" + masa + ", marca=" + marca + ", salsa=" + salsa + ", queso=" + queso + ", relleno=" + relleno + '}';
    }

    
}
