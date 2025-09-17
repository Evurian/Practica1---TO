class Espadachin extends Personaje{
    private int tecnicaEspada;
    
    public Espadachin(String nombre, char genero, int edad, double altura, double peso, int tecnicaEspada){
        super(nombre, genero, edad, altura, peso);
        this.tecnicaEspada = tecnicaEspada;
        // Los espadachines empiezan con una espada básica
        this.agregarObjeto(new Espada("Espada Básica", 15, 10, 8, 10));
    }
    
    public int getTecnicaEspada(){
        return this.tecnicaEspada;
    }
    
    public void setTecnicaEspada(int tecnicaEspada){
        this.tecnicaEspada = tecnicaEspada;
    }
    
    @Override
    public void peleaPersonaje(Personaje oponente){
        double multiplicador = 1.0;
        String ventaja = "";
        
        // Espadachín es fuerte contra Arquero, débil contra Escudero
        if(oponente instanceof Arquero){
            multiplicador = 1.5;
            ventaja = " (VENTAJA DE TIPO)";
        } else if(oponente instanceof Escudero){
            multiplicador = 0.7;
            ventaja = " (DESVENTAJA DE TIPO)";
        }
        
        double poderEfectivo = this.getPoder() * multiplicador;
        double poderOponente = oponente.getPoder();
        
        if(oponente instanceof Espadachin && this != oponente){
            if(this.getPoder() > oponente.getPoder()){
                System.out.println("Ganó el Espadachín: " + this.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 10);
                oponente.setStamina(oponente.getStamina() - 30);
            } else if(this.getPoder() < oponente.getPoder()){
                System.out.println("Ganó el Espadachín: " + oponente.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 30);
                oponente.setStamina(oponente.getStamina() - 10);
            } else {
                System.out.println("Empataron ambos espadachines");
                this.setStamina(this.getStamina() - 20);
                oponente.setStamina(oponente.getStamina() - 20);
            }
        } else {
            if(poderEfectivo > poderOponente){
                System.out.println("Ganó el Espadachín: " + this.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 10);
                oponente.setStamina(oponente.getStamina() - 30);
            } else if(poderEfectivo < poderOponente){
                System.out.println("Ganó el " + oponente.getClass().getSimpleName() + ": " + oponente.getNombre() + 
                                 (multiplicador < 1.0 ? " (VENTAJA DE TIPO)" : ""));
                this.setStamina(this.getStamina() - 30);
                oponente.setStamina(oponente.getStamina() - 10);
            } else {
                System.out.println("Empate entre " + this.getClass().getSimpleName() + " y " + oponente.getClass().getSimpleName());
                this.setStamina(this.getStamina() - 20);
                oponente.setStamina(oponente.getStamina() - 20);
            }
        }
        
        if(this.getStamina() < 0) this.setStamina(0);
        if(oponente.getStamina() < 0) oponente.setStamina(0);
        
        System.out.println(this.getNombre() + " -> Stamina: " + this.getStamina());
        System.out.println(oponente.getNombre() + " -> Stamina: " + oponente.getStamina());
        
        this.morir();
        oponente.morir();
    }
    
    public void ataqueEspada(){
        if(!this.getEstado()){
            System.out.println("El espadachín " + this.getNombre() + " está muerto y no puede atacar.");
            return;
        }
        if(this.getStamina() < 8){
            System.out.println("El espadachín " + this.getNombre() + " no tiene suficiente stamina para atacar.");
            return;
        }
        System.out.println(this.getNombre() + " realiza un ataque con espada (técnica: " + this.tecnicaEspada + ")");
        this.setStamina(this.getStamina() - 8);
    }
    
}