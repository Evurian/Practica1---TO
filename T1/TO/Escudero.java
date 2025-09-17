class Escudero extends Personaje{
    private int resistencia;
    
    public Escudero(String nombre, char genero, int edad, double altura, double peso, int resistencia){
        super(nombre, genero, edad, altura, peso);
        this.resistencia = resistencia;
        // Los escuderos empiezan con un escudo básico
        this.agregarObjeto(new Escudo("Escudo Básico", 12, 8, 10, 15));
    }
    
    public int getResistencia(){
        return this.resistencia;
    }
    
    public void setResistencia(int resistencia){
        this.resistencia = resistencia;
    }
    
    @Override
    public void peleaPersonaje(Personaje oponente){
        double multiplicador = 1.0;
        String ventaja = "";
        
        // Escudero es fuerte contra Espadachín, débil contra Arquero
        if(oponente instanceof Espadachin){
            multiplicador = 1.5;
            ventaja = " (VENTAJA DE TIPO)";
        } else if(oponente instanceof Arquero){
            multiplicador = 0.7;
            ventaja = " (DESVENTAJA DE TIPO)";
        }
        
        double poderEfectivo = this.getPoder() * multiplicador;
        double poderOponente = oponente.getPoder();
        
        if(oponente instanceof Escudero && this != oponente){
            if(this.getPoder() > oponente.getPoder()){
                System.out.println("Ganó el Escudero: " + this.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 10);
                oponente.setStamina(oponente.getStamina() - 30);
            } else if(this.getPoder() < oponente.getPoder()){
                System.out.println("Ganó el Escudero: " + oponente.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 30);
                oponente.setStamina(oponente.getStamina() - 10);
            } else {
                System.out.println("Empataron ambos escuderos");
                this.setStamina(this.getStamina() - 20);
                oponente.setStamina(oponente.getStamina() - 20);
            }
        } else {
            if(poderEfectivo > poderOponente){
                System.out.println("Ganó el Escudero: " + this.getNombre() + ventaja);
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
    
    public void bloquear(){
        if(!this.getEstado()){
            System.out.println("El escudero " + this.getNombre() + " está muerto y no puede bloquear.");
            return;
        }
        if(this.getStamina() < 3){
            System.out.println("El escudero " + this.getNombre() + " no tiene suficiente stamina para bloquear.");
            return;
        }
        System.out.println(this.getNombre() + " se defiende con su escudo (resistencia: " + this.resistencia + ")");
        this.setStamina(this.getStamina() - 3);
    }
    
    
}