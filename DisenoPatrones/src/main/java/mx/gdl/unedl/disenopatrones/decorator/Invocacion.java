package mx.gdl.unedl.disenopatrones.decorator;

/**
 *
 * @author mefisto
 */
public class Invocacion {
    public static void main(String[] args) {
         ICafe cafe = new CafeAmericano();
         System.out.println("Cafe de base");
         System.out.println(cafe.getDescripcion());
         System.out.println(cafe.getPrecio());
         
         System.out.println("Tipos de Cafe");
         ICafe cafeolla = new CafeOlla(cafe);
         System.out.println(cafeolla.getDescripcion());
         System.out.println(cafeolla.getPrecio());
    }
    
}
