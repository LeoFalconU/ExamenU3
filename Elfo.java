public class Elfo extends Criatura {
    
    protected String arma;
    protected int agilidad;

    public Elfo(String nombre, int edad, String tipo, int nivel, String arma, int agilidad){
        super(nombre, edad, tipo, nivel);
        this.arma = arma;
        this.agilidad = agilidad;
    }

    public void disparar () {
        System.out.println("El elfo "+  this.getNombre() + " dispara su " + arma);
    }

    public void entrenarAgilidad (){
        agilidad = agilidad + 5;
    }

    public void mostrarAgilidad (){
        System.out.println("Agilidad: " + agilidad);
    }
}
