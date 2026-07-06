package mx.gdl.unedl.disenopatrones.estructurales.composite;

/**
 *
 * @author mefisto
 */
public class Platillo implements IComponenteMenu{

    private final String nombre_platillo;
    
    public Platillo(String nombre_platillo) {
        this.nombre_platillo = nombre_platillo;
    }
    
    @Override
    public void mostrar() {
        System.out.println("🌮​ Platillo: " + this.nombre_platillo);   
    }
    
}
