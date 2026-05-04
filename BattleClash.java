// Clase base para personajes
class Personaje {
    private String nombre;
    private int vida;

    // Constructor
    public Personaje(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
        System.out.println(nombre + " ha entrado en la arena con " + vida + " puntos de vida.");
    }

    // Destructor simulado
    @Override
    protected void finalize() throws Throwable {
        System.out.println(nombre + " ha sido eliminado del juego.");
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void recibirDanio(int danio) {
        vida -= danio;
        if (vida < 0) vida = 0;
        System.out.println(nombre + " recibe " + danio + " de daño. Vida restante: " + vida);
    }

    public void atacar(Personaje enemigo, String ataque, int danio) {
        System.out.println(nombre + " usa " + ataque + " contra " + enemigo.getNombre());
        enemigo.recibirDanio(danio);
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}

// Clase principal
public class BattleClash {
    public static void main(String[] args) {
        // Crear personajes
        Personaje goku = new Personaje("Goku", 100);
        Personaje vegeta = new Personaje("Vegeta", 100);
        Personaje luffy = new Personaje("Luffy", 100);
        Personaje zoro = new Personaje("Zoro", 100);

        // Ejemplo de ataques equilibrados
        goku.atacar(luffy, "Kamehameha", 25);
        luffy.atacar(goku, "Red Hawk", 20);

        vegeta.atacar(zoro, "Big Bang Attack", 30);
        zoro.atacar(vegeta, "Ashura", 28);

        // Cambio de personajes (simulado)
        System.out.println("Cambio de personaje: Goku sale, Vegeta entra.");
        
        // Ataque combinado
        goku.atacar(zoro, "Combo con Vegeta", 35);

        // Estado final
        System.out.println("Estado final:");
        System.out.println(goku.getNombre() + " vida: " + goku.getVida());
        System.out.println(vegeta.getNombre() + " vida: " + vegeta.getVida());
        System.out.println(luffy.getNombre() + " vida: " + luffy.getVida());
        System.out.println(zoro.getNombre() + " vida: " + zoro.getVida());
    }
}
