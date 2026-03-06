public class Elfo extends Criatura {

    //Atributos

    protected String arma;
    protected int agilidad;

    //Constructor

    public Elfo(String nombre,int edad,String tipo,int nivel,String arma,int agilidad){

        super(nombre, edad, tipo, nivel);
        this.arma = arma;
        this.agilidad = agilidad;
        
    }
    
    //Metodos
    public void disparar(){


        System.out.println("El elfo "+ this.getNombre()+ " dispara su "+ this.arma);


    }

    public void entrenarAgilidad(){

        agilidad = this.agilidad + this.getNivel();

        System.out.println("Aumentaste la agilidad de tu elfo en 5. ");

    }

    public void mostrarAgilidad(){

        System.out.println("Agilidad actual: "+ this.agilidad);

    }
}
