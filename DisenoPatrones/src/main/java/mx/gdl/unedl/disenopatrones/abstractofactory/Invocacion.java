package mx.gdl.unedl.disenopatrones.abstractofactory;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
        UIFactory factory = new WindowsUIFactory();
        IComponente comBut= factory.creaButton();
        IComponente comCbx= factory.creaCheckBox();
        
        comBut.paint();
        comCbx.paint();
        
        factory = new MacOSUIFactory();
        comBut  = factory.creaButton();
        comCbx  = factory.creaCheckBox();
        
        comBut.paint();
        comCbx.paint();
    }
    
}
