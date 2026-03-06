public class Criatura {

    //Atributos

    private String nombre;
    private int edad;
    private String tipo;
    private int nivel;

    static int totalCriaturas;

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
}
