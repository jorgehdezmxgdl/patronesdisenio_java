package mx.gdl.unedl.disenopatrones.estructurales.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author mefisto
 */
public class Texto {
    private static Map<String, TipoLetra> tipoLetra = new HashMap<>();
  
    static TipoLetra get(String letra, int tamanio) {
        String fuente = letra + tamanio;
        if (!tipoLetra.containsKey(fuente)) {
           tipoLetra.put(fuente, new TipoLetra(letra, tamanio));
        }
        return tipoLetra.get(fuente);
    } 
}
