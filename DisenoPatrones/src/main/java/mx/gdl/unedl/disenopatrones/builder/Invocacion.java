package mx.gdl.unedl.disenopatrones.builder;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        Pizzero pizzero      = new Pizzero();
        PizzaBuilder hawaina = new HawainaPizza();
        pizzero.setBuilder(hawaina);
        Pizza phawaina  = pizzero.crearPizza();
        System.out.println("Pizza terminada: " +
                phawaina.toString());
        }
    
}
