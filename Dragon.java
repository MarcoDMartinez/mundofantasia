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

    public void escupirFuego(){

        fuego = fuego + this.getNivel();

        System.out.println("El dragón "+ this.getNombre()+ " lanza fuego!");

        fuego = fuego - 10;

    }

        public void mostrarFuego(){

        System.out.println("Nivel de fuego: "+ this.fuego);

    }

        public void volar(){

        System.out.println("El dragón "+ this.getNombre()+ " vuela por el cielo!");

    }
    
}
