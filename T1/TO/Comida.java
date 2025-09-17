class Comida {
    private String nombre;
    private int energia;
    
    public Comida(String nombre, int energia){
        this.nombre = nombre;
        this.energia = energia; 
    }
    
    public String getNombre(){
        return nombre;
    }

    public int getEnergia(){
        return energia;
    }

}
