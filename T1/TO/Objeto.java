class Objeto{
  private String nombre;
  protected int fuerza;
  protected int agilidad;
  protected int inteligencia;
  
  public Objeto(String nombre, int fuerza, int agilidad, int inteligencia){
    this.nombre = nombre;
    this.fuerza = fuerza;
    this.agilidad = agilidad;
    this.inteligencia = inteligencia;
  }
  
  public void setNombre(String nombre){
    this.nombre = nombre;
  }
  
  public String getNombre(){
    return this.nombre;
  }
  
  public void setFuerza(int fuerza){
    this.fuerza = fuerza;
  }
  
  public int getFuerza(){
    return this.fuerza;
  }
  
  public void setAgilidad(int agilidad){
    this.agilidad = agilidad;
  }
  
  public int getAgilidad(){
    return this.agilidad;
  }
  
  public void setInteligencia(int inteligencia){
    this.inteligencia = inteligencia;
  }
  
  public int getInteligencia(){
    return this.inteligencia;
  }
  
  public double nivelPoder(){
    return (this.agilidad + this.fuerza) * 1.0 / this.inteligencia;
  }
  
  public void mostrarObjeto(){
    System.out.println("Nombre: " + getNombre() + " - Nivel Poder: " + nivelPoder());
  }
}