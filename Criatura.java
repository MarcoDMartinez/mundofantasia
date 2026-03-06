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
}
