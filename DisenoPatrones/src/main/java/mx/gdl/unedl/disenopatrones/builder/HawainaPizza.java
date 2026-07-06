package mx.gdl.unedl.disenopatrones.builder;

/**
 *
 * @author mefisto
 */
public class HawainaPizza implements PizzaBuilder {
    private Pizza pizza = new Pizza();
    public void buildMasa() {
       pizza.setMasa("Haciendo una masa fina y delgada");
    }
    public void buildSalsa(){ 
       pizza.setSalsa("moler jitomate, cebolla y oregano");
    }
    public void buildQueso() {
        pizza.setQueso("espolvorear queso mozarrella y cheddar");
    }
    public void buildRelleno() {
        pizza.setRelleno("poner piña y jamon");
    }
    public Pizza getPizza(){
        return pizza;
    }   
}
