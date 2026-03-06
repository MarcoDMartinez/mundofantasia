public class Criatura {

    //Atributos

    private String nombre;
    private int edad;
    private String tipo;
    private int nivel;

    static int totalCriaturas = 0;

    //Constructores

    public Criatura(){

    }
    
    public Criatura(String nombre,int  edad,String tipo,int nivel){

        this.nombre = nombre;
        this.edad = edad;
        this.tipo = tipo;
        this.nivel = nivel;

    }

    //Metodos

    public void mostrarInfo(){
        System.out.println("Nombre: "+ this.nombre);
        System.out.println("Edad: "+ this.edad);
        System.out.println("Tipo: "+ this.tipo);
        System.out.println("Nivel: "+ this.nivel);
    }

    public void presentarse(){
        System.out.println("La criatura "+ this.nombre+ " aparece en el bosque.");
    }

    public void subirNivel(){

        this.nivel = nivel + 1;

    }

        public void entrenar(){

        this.nivel = nivel + 2;
        
    }

    //Setters

    public void setNombre(String nombre){

        this.nombre = nombre;

    }

    public void setEdad(int edad){

        this.edad = edad;

    }

    public void setTipo(String tipo){

        this.tipo = tipo;

    }

    public void setNivel(int nivel){

        this.nivel = nivel;

    }

    // Getters

    public String getNombre(){

        return this.nombre;
    }

    public int getEdad(){

        return this.edad;
    }

    public String getTipo(){

        return this.tipo;
    }

    public int getNivel(){

        return this.nivel;
    }
}
