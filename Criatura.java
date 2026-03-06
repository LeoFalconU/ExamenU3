public class Criatura {
    
    String nombre;
    int edad;
    String tipo;
    int nivel;
    static int totalCriaturas;

    public Criatura (){

    }

    public Criatura (String nombre, int edad, String tipo, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.tipo = tipo;
        this.nivel = nivel;

    }

    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Tipo: " + tipo);
        System.out.println("Nivel: " + nivel);
    }
}
