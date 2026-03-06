public class Main {
    public static void main(String[] args) {
        

        PedirDatos pd = new PedirDatos();


        int opcion = 0;
do {
    

        System.out.println("¿Que haras el día de hoy?");
        System.out.println("1-Crear Dragon");
        System.out.println("2-Crear Elfo");
        System.out.println("3-Mostrar el total de Criaturas");
        opcion = pd.pedirEntero("Elige una opción");



            switch (opcion){
                case 1:
                    String nombred1 = pd.pedirCadna("Ingresa el nombre");
                    int edadd1 = pd.pedirEntero("Ingresa el nivel");
                    String tipod1 = pd.pedirCadna("Ingresa el tipo");
                    int niveld1 = pd.pedirEntero("Ingresa el nivel");
                    int fuegod1 = pd.pedirEntero("Ingresa el fuego");
                    int alasd1 = pd.pedirEntero("Ingresa las alas");

                    Dragon d1 = new Dragon(nombred1, edadd1, tipod1, niveld1, fuegod1, alasd1);
                    d1.mostrarInfo();
                    d1.presentarse();
                    d1.escupirFuego();
                    d1.mostrarFuego();
                    d1.contadorCriatura();

                    
                break;

                case 2:
                    String nombree1 = pd.pedirCadna("Ingresa el nombre");
                    int edade1 = pd.pedirEntero("Ingresa el nivel");
                    String tipoe1 = pd.pedirCadna("Ingresa el tipo");
                    int nivele1 = pd.pedirEntero("Ingresa el nivel");
                    String armae1 = pd.pedirCadna("Ingresa el arma");
                    int agilidade1 = pd.pedirEntero("Ingresa la agilidad");

                    Elfo e1 = new Elfo(nombree1, edade1, tipoe1, nivele1, armae1, agilidade1);
                    e1.mostrarInfo();
                    e1.presentarse();
                    e1.disparar();
                    e1.entrenarAgilidad();
                    e1.mostrarAgilidad();
                    e1.contadorCriatura();


                break;

                case 3:
                System.out.println("Total de Criaturas: ");
                break;
                default:
                System.out.println("Hasta Luego");
                break;
    } 
} while (opcion !=4);            


    }
    }
