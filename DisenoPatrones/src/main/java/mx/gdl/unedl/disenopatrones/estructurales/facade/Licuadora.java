package mx.gdl.unedl.disenopatrones.estructurales.facade;

/**
 *
 * @author mefisto
 */
public class Licuadora {
    private Cuchillas cuchillas;
    private Vaso      vaso;
    private String    marca;
    private String    modelo;
    
    public Licuadora(String marca, String modelo) {
        this.marca  = marca;
        this.modelo = modelo;
        switch (this.marca) {
            case "patito":
                switch (this.modelo) {
                    case "AX01": 
                      cuchillas = new Cuchillas(3, 1);
                      vaso      = new  Vaso(950, "plastico");
                      break;
                    case "T67A":
                      cuchillas = new Cuchillas(4, 3);
                      vaso      = new  Vaso(950, "vidrio");
                      break;
                }    
                break;
            case "acme":
                switch (this.modelo) {
                    case "MMX01": 
                      cuchillas = new Cuchillas(2, 1);
                      vaso      = new  Vaso(250, "plastico");
                      break;
                    case "MMX02":
                      cuchillas = new Cuchillas(6, 6);
                      vaso      = new  Vaso(950, "cristal");
                      break;
                }
                break;
            }        
    }   

    public void moler() {
        System.out.println(this.vaso.toString());
        System.out.println(this.cuchillas.toString());                
    }    
}
