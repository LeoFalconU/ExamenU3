public class Criatura {
    
    private String nombre;
    private int edad;
    private String tipo;
    private int nivel;
    int totalCriaturas = 0;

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
        totalCriaturas = totalCriaturas +1;
    }

    public void presentarse (){
        System.out.println("La criatura " + nombre + "aparece en el bosque");
    }

    public void subirNivel (){
        nivel = nivel + 1;
    }

    public void entranar (){
        nivel = nivel + 2;
    }

    public void setNombre (String nombre){
        this.nombre = nombre;
    }

    public String getNombre () {
        return this.nombre;
    }

    public void setEdad (int edad){
        this.edad = edad;
    }

    public int getEdad () {
        return this.edad;
    }

    public void setTipo (String tipo){
        this.tipo = tipo;
    }

    public String getTipo () {
        return this.tipo;
    }

    public void setNivel (int nivel){
        this.nivel = nivel;
    }

    public int getNivel () {
        return this.nivel;
    }

    public void contadorCriatura (){
        System.out.println("El total de criaturas es: " + totalCriaturas );
    }
}
