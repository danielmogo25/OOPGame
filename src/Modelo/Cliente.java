package Modelo;

// Un cliente de la postreria: tiene un nombre y el postre que pide.
public class Cliente {

    private String nombre;
    private int paciencia;
    private Postre postrePedido;

    // Crea un cliente con su nombre, su paciencia y el postre que pidio
    public Cliente(String nombre, int paciencia, Postre postrePedido) {
        this.nombre = nombre;
        this.paciencia = paciencia;
        this.postrePedido = postrePedido;
    }

    // Devuelve el nombre del cliente
    public String getNombre() {
        return nombre;
    }

    // Devuelve el postre que pidio el cliente
    public Postre getPostre() {
        return postrePedido;
    }
}
