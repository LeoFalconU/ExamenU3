public class Dragon extends Criatura {

    protected int fuego;
    protected int alas;

    public Dragon (String nombre, int edad, String tipo, int nivel, int fuego, int alas){
        super(nombre, edad, tipo, nivel);
        this.fuego = fuego;
        this.alas = alas;
    }
    
    public void escupirFuego (){
        System.out.println("El dragón " +  this.getNombre() + " lanza fuego");
        fuego = fuego - 10;
    }
    public void mostrarFuego (){
        System.out.println("Nivel de Fuego: " + fuego);
    
    }

    public void volar (){
        System.out.println("El dragón " + this.getNombre() + " vuela por el cielo");
    }

}
