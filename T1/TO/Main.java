public class Main{
  public static void main(String[] args){
    Arquero robin = new Arquero("Robin Hood", 'M', 25, 1.75, 70, 15);
        Espadachin arturo = new Espadachin("Rey Arturo", 'M', 30, 1.80, 80, 18);
        Escudero lancelot = new Escudero("Lancelot", 'M', 28, 1.78, 75, 20);
        
        System.out.println("=== PERSONAJES CREADOS ===");
        robin.mostrarPersonaje();
        System.out.println("Poder total: " + robin.getPoder());
        System.out.println();
        
        arturo.mostrarPersonaje();
        System.out.println("Poder total: " + arturo.getPoder());
        System.out.println();
        
        lancelot.mostrarPersonaje();
        System.out.println("Poder total: " + lancelot.getPoder());
        System.out.println();
        
        // Demostrar sistema de ventajas
        System.out.println("=== SISTEMA DE VENTAJAS ===");
        System.out.println("Arquero > Escudero > Espadachín > Arquero");
        System.out.println();
        
        System.out.println("--- Arquero vs Escudero (Arquero tiene ventaja) ---");
        robin.peleaPersonaje(lancelot);
        System.out.println();
        
        // Restaurar stamina para más peleas
        robin.setStamina(100);
        arturo.setStamina(100);
        
        System.out.println("--- Espadachín vs Arquero (Espadachín tiene ventaja) ---");
        arturo.peleaPersonaje(robin);
        System.out.println();
        
        // Habilidades especiales
        System.out.println("=== HABILIDADES ESPECIALES ===");
        robin.dispararFlecha();
        arturo.ataqueEspada();
        lancelot.bloquear();
  }
}