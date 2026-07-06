package mx.gdl.unedl.disenopatrones.estructurales.composite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mefisto
 */
public class CreacionMenu implements IComponenteMenu{
    private final String nombre_platillo;
    private List<IComponenteMenu> listado = new ArrayList();
    
    public CreacionMenu(String nombre_platillo) {
        this.nombre_platillo = nombre_platillo;
    }
    
    public void adicionar(IComponenteMenu nuevo_platillo) {
        listado.add(nuevo_platillo);
    }
   
    @Override
    public void mostrar() {
        for (IComponenteMenu platillo : listado) {
            platillo.mostrar();
        }
    }
    
}
