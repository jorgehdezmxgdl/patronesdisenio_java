package mx.gdl.unedl.disenopatrones.abstractofactory;

/**
 *
 * @author mefisto
 */
public class MacOSUIFactory implements UIFactory{

    @Override
    public IComponente creaButton() {
        return new MacButton();
    }

    @Override
    public IComponente creaCheckBox() {
        return new MacCheckBox();
    }
    
}
