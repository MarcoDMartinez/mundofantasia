import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int seleccion = 0;

        Criatura contador = new Criatura();

        do {

            System.out.println("--MUNDO DE FANTASIA--");
            System.out.println(" ");
            System.out.println("1. Crear Dragón");
            System.out.println("2. Crear Elfo");
            System.out.println("3. Mostrar total de criaturas");
            System.out.println("4. Salir");

            seleccion = sc.nextInt();

            switch (seleccion) {
                case 1:

                PedirDatos pd = new PedirDatos();

                String nombre = pd.pedirCadna("Escribe el nombre de tu dragón");
                int edad = pd.pedirEntero("Escribe la edad de tu dragón");
                String tipo = pd.pedirCadna("Escribe el tipo de tu dragón");
                int nivel = pd.pedirEntero("Escribe el nivel de tu dragón");
                int fuego = pd.pedirEntero("Escribe el poder de fuego de tu dragón");
                int alas = pd.pedirEntero("Escribe la fuerza de las alas de tu dragón");

                Dragon dragonnuevo = new Dragon(nombre, edad, tipo, nivel, fuego, alas);

                dragonnuevo.mostrarInfo();
                dragonnuevo.presentarse();
                dragonnuevo.escupirFuego();
                dragonnuevo.mostrarFuego();

                contador.totalCriaturas = + 1;
                    
                    break;

                case 2:
                    
                 nombre = pd.pedirCadna("Escribe el nombre de tu elfo");
                 edad = pd.pedirEntero("Escribe la edad de tu elfo");
                 tipo = pd.pedirCadna("Escribe el tipo de tu elfo");
                 nivel = pd.pedirEntero("Escribe el nivel de tu elfo");
                 String arma = pd.pedirCadna("Escrbie el tipo de arma");
                 int agilidad = pd.pedirEntero("Escribe la agilidad de tu elfo");

                Elfo elfonuevo = new Elfo(nombre, edad, tipo, nivel, arma, agilidad);

                    break;
            
                default:

                System.out.println("Opción invalida, prueba de nuevo.");

                    break;
            }

        } while (seleccion == 4);
    }
}