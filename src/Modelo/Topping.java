package Modelo;

// Un topping es lo que va encima de la base (panela, queso, arequipe, etc).
// Esta clase es abstracta: no se usa sola, se usa por medio de
// ToppingSolido y ToppingLiquido, que la heredan.
public abstract class Topping {

    // Nombre del topping
    protected String nombre;

    // Cuantas porciones lleva el postre ahora mismo
    protected int porcionesServidas;

    // Maximo de porciones que se pueden poner
    protected int maxServir;

    // Crea el topping con su nombre y su maximo de porciones
    protected Topping(String nombre, int maxServir) {
        this.nombre = nombre;
        this.maxServir = maxServir;
        this.porcionesServidas = 0;
    }

    // Intenta agregar una porcion mas.
    // Devuelve true si se pudo y false si ya llego al maximo.
    public boolean solicitar() {
        if (porcionesServidas >= maxServir) {
            return false;
        }
        porcionesServidas++;
        return true;
    }

    // Cada tipo de topping se sirve a su manera (lo define cada hijo)
    public abstract void servir();

    // Deja las porciones en cero
    public void reiniciar() {
        this.porcionesServidas = 0;
    }

    // Devuelve el nombre del topping
    public String getNombre() {
        return nombre;
    }

    // Devuelve cuantas porciones lleva
    public int getPorcionesServidas() {
        return porcionesServidas;
    }

    // Devuelve el maximo de porciones permitido
    public int getMaxServir() {
        return maxServir;
    }
}
