class Arquero extends Personaje{
    private int precision;
    
    public Arquero(String nombre, char genero, int edad, double altura, double peso, int precision){
        super(nombre, genero, edad, altura, peso);
        this.precision = precision;
        // Los arqueros empiezan con un arco básico
        this.agregarObjeto(new Arco("Arco Básico", 5, 15, 12, 8));
    }
    
    public int getPrecision(){
        return this.precision;
    }
    
    public void setPrecision(int precision){
        this.precision = precision;
    }
    
    @Override
    public void peleaPersonaje(Personaje oponente){
        double multiplicador = 1.0;
        String ventaja = "";
        
        // Arquero es fuerte contra Escudero, débil contra Espadachín
        if(oponente instanceof Escudero){
            multiplicador = 1.5;
            ventaja = " (VENTAJA DE TIPO)";
        } else if(oponente instanceof Espadachin){
            multiplicador = 0.7;
            ventaja = " (DESVENTAJA DE TIPO)";
        }
        
        double poderEfectivo = this.getPoder() * multiplicador;
        double poderOponente = oponente.getPoder();
        
        if(oponente instanceof Arquero && this != oponente){
            // Arquero vs Arquero - usar multiplicador para el oponente también
            if(this.getPoder() > oponente.getPoder()){
                System.out.println("Ganó el Arquero: " + this.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 10);
                oponente.setStamina(oponente.getStamina() - 30);
            } else if(this.getPoder() < oponente.getPoder()){
                System.out.println("Ganó el Arquero: " + oponente.getNombre() + ventaja);
                this.setStamina(this.getStamina() - 30);
                oponente.setStamina(oponente.getStamina() - 10);
            } else {
                System.out.println("Empataron ambos arqueros");
                this.setStamina(this.getStamina() - 20);
                oponente.setStamina(oponente.getStamina() - 20);
            }
        } else {
            if(poderEfectivo > poderOponente){
                System.out.println("Ganó el Arquero: " + this.getNombre() + ventaja);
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
        
        // Asegurar que stamina no sea negativa
        if(this.getStamina() < 0) this.setStamina(0);
        if(oponente.getStamina() < 0) oponente.setStamina(0);
        
        System.out.println(this.getNombre() + " -> Stamina: " + this.getStamina());
        System.out.println(oponente.getNombre() + " -> Stamina: " + oponente.getStamina());
        
        this.morir();
        oponente.morir();
    }
    
    public void dispararFlecha(){
        if(!this.getEstado()){
            System.out.println("El arquero " + this.getNombre() + " está muerto y no puede disparar.");
            return;
        }
        if(this.getStamina() < 5){
            System.out.println("El arquero " + this.getNombre() + " no tiene suficiente stamina para disparar.");
            return;
        }
        System.out.println(this.getNombre() + " dispara una flecha con precisión " + this.precision);
        this.setStamina(this.getStamina() - 5);
    }
    
}