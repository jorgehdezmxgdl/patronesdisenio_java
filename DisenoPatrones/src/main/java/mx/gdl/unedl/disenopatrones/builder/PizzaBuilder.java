package mx.gdl.unedl.disenopatrones.builder;

/**
 *
 * @author mefisto
 */
public interface PizzaBuilder {
    public void buildMasa();
    public void buildSalsa();
    public void buildQueso();
    public void buildRelleno();
    public Pizza getPizza();    
}
