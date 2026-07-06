package mx.gdl.unedl.disenopatrones.estructurales.adapter;

/**
 *
 * @author mefisto
 */
public class AdaptadorCasette  implements IReproductorMusica{

    private final ReproductorCassette reproduce_cassette;
    
    public AdaptadorCasette(ReproductorCassette reproduce_cassette) {
        this.reproduce_cassette = reproduce_cassette;
    }
    
    @Override
    public void reproducir(String nombre_archivo) {
        String quitaExtension  = nombre_archivo.replace(".mp3","");
        this.reproduce_cassette.inicia_reproduccion(quitaExtension);
    }    
  
}
