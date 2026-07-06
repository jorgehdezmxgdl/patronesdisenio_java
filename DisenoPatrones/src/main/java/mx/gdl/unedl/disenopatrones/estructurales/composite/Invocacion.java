package mx.gdl.unedl.disenopatrones.estructurales.composite;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        Platillo pozole      = new Platillo("pozole");
        Platillo tacos       = new Platillo("tacos");
        Platillo enchiladas  = new Platillo("enchiladas");
        Platillo quesadillas = new Platillo("quesadillas");
        
        Platillo flan        = new Platillo("flan");
        Platillo pastel      = new Platillo("pastel de chocolate");
        
        CreacionMenu mexicana  = new CreacionMenu("mexicana");
        CreacionMenu postres   = new CreacionMenu("postres");
        CreacionMenu donapetra = new CreacionMenu("Cenaduría Doña Petra");
        
        mexicana.adicionar(pozole);
        mexicana.adicionar(tacos);
        mexicana.adicionar(enchiladas);
        mexicana.adicionar(quesadillas);
        
        postres.adicionar(flan);
        postres.adicionar(pastel);
        
        donapetra.adicionar(mexicana);
        donapetra.adicionar(postres);
        
        donapetra.mostrar();
        
    }
}
