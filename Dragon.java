public class Dragon extends Criatura {

    //Atributos
    
    protected int fuego;
    protected int alas;

    //Constructor

    public Dragon(String nombre,int edad,String tipo,int nivel,int fuego,int alas){

        super(nombre, edad, tipo, nivel);
        this.fuego = fuego;
        this.alas = alas;

    }
    
}
