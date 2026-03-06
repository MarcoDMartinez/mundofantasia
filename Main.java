import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int seleccion = 0;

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

                Dragon dragonnuevo = new Dragon(nombre, edad, tipo, nivel, edad, nivel);

                dragonnuevo.mostrarInfo();
                dragonnuevo.presentarse();
                dragonnuevo.escupirFuego();
                dragonnuevo.mostrarFuego();
                    
                    break;
            
                default:

                System.out.println("Opción invalida, prueba de nuevo.");

                    break;
            }

        } while (seleccion == 4);
    }
}