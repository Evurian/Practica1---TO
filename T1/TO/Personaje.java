import java.util.ArrayList;
class Personaje{
  private String nombre;
  private char genero;
  private int edad;
  private double altura;
  private double peso;
  private ArrayList<Objeto> inventario;
  private double poder;
  private int stamina;
  private boolean estado;
  private int vida;
  
  public Personaje(String nombre,  char genero, int edad, double altura, double peso){
    this.nombre = nombre;
    this.genero = genero;
    this.edad = edad;
    this.altura = altura;
    this.peso = peso;
    this.inventario = new ArrayList<>();
    this.poder = 0;
    this.vida = 100;
    this.stamina = 100;
    this.estado = true;
  }
  public boolean getEstado(){
    return this.estado;
  }
  public int getVida(){
    return this.vida;
  }
  public void setVida(){
    this.vida = vida;
  }
  public void setNombre (String nombre){
    this.nombre = nombre;
  }
  
  public String getNombre(){
    return this.nombre;
  }
  
  public void setGenero(char genero){
    this.genero = genero;
  }
  
  public char getGenero(){
    return this.genero;
  }
  
  public void setEdad(int edad){
    this.edad = edad;
  }
  
  public int getEdad(){
    return this.edad;
  }
  
  public void setAltura(double altura){
    this.altura = altura;
  }
  
  public double getAltura(){
    return this.altura;
  }
  
  public void setPeso(double peso) {
    this.peso = peso;
  }
  
  public double getPeso(){
    return this.peso;
  }
  
  public double getPoder(){
    return this.poder;
  }
  public int getStamina(){
    return this.stamina;
  }
  public void setStamina(int stamina){
    this.stamina = stamina;
  }
  
  public void agregarObjeto(Objeto n){
    this.inventario.add(n);
    this.poder += n.nivelPoder();
  }
  
  public void peleaPersonaje(Personaje n){
    if(this.poder > n.getPoder()){
        System.out.println("Ganó el Personaje: " + nombre);
        this.stamina -= 10; // el ganador se cansa menos
        n.setStamina(n.getStamina() - 30); // el perdedor se cansa más
    } else if (this.poder < n.getPoder()){
        System.out.println("Ganó el Personaje: " + n.getNombre());
        this.stamina -= 30;
        n.setStamina(n.getStamina() - 10);
    } else {
        System.out.println("Empataron ambos personajes");
        this.stamina -= 20;
        n.setStamina(n.getStamina() - 20);
    }

    if(this.stamina < 0) this.stamina = 0;
    if(n.getStamina() < 0) n.setStamina(0);

    System.out.println(this.nombre + " -> Stamina: " + this.stamina);
    System.out.println(n.getNombre() + " -> Stamina: " + n.getStamina());

    this.morir();
    n.morir();
  }

  public void comer(Comida c){
    if((!this.estado)){
      System.out.println("El personaje " + this.nombre + " está muerto y no puede comer.");
      return;
    }

    this.stamina += c.getEnergia();
    if(this.stamina > 100){
        this.stamina = 100;
    }
    System.out.println(nombre + " comió " + c.getNombre() + " y recuperó " + c.getEnergia() + " de stamina. Stamina actual: " + this.stamina);
  }

  public void mostrarPersonaje(){
    System.out.println("Nombre: " + nombre + " - Edad: " + edad + " - Genero: " + genero + " - Altura: " + altura + " - Peso: " + peso);
    System.out.println("\tObjetos");
    for (Objeto i:inventario) {
      i.mostrarObjeto();
    }
  }

  public void morir(){
    if(this.stamina <= 0 || this.vida <= 0){
      this.estado = false;
      System.out.println("El personaje " + this.nombre + " a muerto");
    }
  }

}