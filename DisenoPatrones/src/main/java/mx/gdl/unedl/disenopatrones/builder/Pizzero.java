package mx.gdl.unedl.disenopatrones.builder;

/**
 *
 * @author mefisto
 */
public class Pizzero {
   private PizzaBuilder pizzabuilder;
   
   public void setBuilder(PizzaBuilder pizzabuilder) {
       this.pizzabuilder = pizzabuilder;
   }
   
   public Pizza crearPizza() {
       this.pizzabuilder.buildMasa();
       this.pizzabuilder.buildSalsa();
       this.pizzabuilder.buildQueso();
       this.pizzabuilder.buildRelleno();
       return pizzabuilder.getPizza();
   }
}
