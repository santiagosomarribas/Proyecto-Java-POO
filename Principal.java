//Esta  es la clase base, abstract significa que no podemos
//crear copiar de la clase, solo es la base de todo
abstract class Animal {
    //Definicion de proiedades
    protected String nombre;
    private int edad;

    //Este es el constructor àra crear un objeto animal
    public Animal(String nombre, int edad) {
    this.nombre = nombre;
    this.edad = edad;
    }
//############################Métodos########################
//El primer método de esta clase es para imprimir los valores
// de sus atributos en pantalla
// ##########################################################
public void mostrarInfo() {
    System.out.println("Nombre " + nombre + " edad: " + edad);
}


//Destructor, destruye el objeto y lo limpia de memoria
//En java no existe un destructor como tal pero podemos emularlo
// con super.finalize()
@Override
protected void finalize() throws Throwable {
super.finalize();
    } 
}

class Perro extends Animal{
    private String raza;

    public Perro(String nombre, int edad, String raza){
        super(nombre, edad);
        this.raza = raza;
    }
}


//Este es el programa principal
public class Principal {
    public static void main (String[] args){
        Animal mascota;//declaramos una variable tipo animal
        mascota=new Perro("Frufru",1,"Boxer");//Creamos una nueva instancia perro
        mascota.mostrarInfo();
    }
}
