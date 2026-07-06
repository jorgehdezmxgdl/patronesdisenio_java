package mx.gdl.unedl.disenopatrones.abstractofactory;

/**
 *
 * @author mefisto
 */
public class WindowsUIFactory implements UIFactory {

    @Override
    public IComponente creaButton() {
        return new WindowsButton();
    }

    @Override
    public IComponente creaCheckBox() {
        return new WindowsCheckBox();
    }
    
}
