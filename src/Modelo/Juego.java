/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author danielmogollon
 */
public class Juego {

    private int dificultad;
    private int maxToppingsPedido;     // maximo de toppings distintos que puede pedir un cliente
    private double multiplicadorPuntos; // por cuanto se multiplican los puntos
    private int numClientes;
    private String[] nombres;
    private List<Cliente> clientes;
    private int clienteActual;         // posicion del cliente que se esta atendiendo
    private int puntaje;               // puntaje total
    private int ultimoPuntaje;         // puntos del ultimo postre
    private boolean juegoTerminado;

    private Postre postreEnPreparacion; // el postre que el jugador esta armando
    private Random rnd = new Random();

    // Ingredientes que hay en la postreria
    private static final String[] BASES = {"Mazamorra", "Arroz con Leche"};
    private static final String[] SOLIDOS = {"Panela", "Queso", "Bocadillo"};
    private static final String[] LIQUIDOS = {"Leche Condensada", "Arequipe"};

    // Crea el juego segun la dificultad (1 facil, 2 medio, 3 dificil)
    public Juego(int dificultad) {
        this.dificultad = dificultad;

        // Nombres que pueden tener los clientes
        this.nombres = new String[]{
            "Carlos", "Maria", "Juan", "Luisa", "Andres",
            "Camila", "Diego", "Valentina", "Santiago", "Sofia"
        };

        // Segun la dificultad cambia la cantidad de clientes, los toppings y los puntos
        switch (dificultad) {
            case 2:
                numClientes = 8;
                maxToppingsPedido = 3;
                multiplicadorPuntos = 1.5;
                break;
            case 3:
                numClientes = 12;
                maxToppingsPedido = 4;
                multiplicadorPuntos = 2.0;
                break;
            default:
                // Cualquier otro numero se toma como facil
                numClientes = 5;
                maxToppingsPedido = 2;
                multiplicadorPuntos = 1.0;
                break;
        }

        // Valores del inicio de la partida
        this.puntaje = 0;
        this.ultimoPuntaje = 0;
        this.clienteActual = 0;
        this.juegoTerminado = false;
        this.clientes = new ArrayList<>();
        this.postreEnPreparacion = new Postre();

        generarClientes();
    }

    // Crea todos los clientes de la partida, cada uno con un nombre al azar
    // y un postre pedido al azar
    private void generarClientes() {
        for (int i = 0; i < numClientes; i++) {
            String nombre = nombres[rnd.nextInt(nombres.length)];
            clientes.add(new Cliente(nombre, 100, crearPostrePedido()));
        }
    }

    // Crea el postre que pide un cliente: una base y varios toppings al azar
    private Postre crearPostrePedido() {
        Postre objetivo = new Postre();

        // Escoge una base al azar
        objetivo.agregarBase(new Base(BASES[rnd.nextInt(BASES.length)]));

        // Junta todos los toppings (solidos y liquidos) en una sola lista
        List<String> opciones = new ArrayList<>();
        for (String s : SOLIDOS) {
            opciones.add(s);
        }
        for (String l : LIQUIDOS) {
            opciones.add(l);
        }
        int totalOpciones = opciones.size();

        // Decide cuantos toppings distintos pide (minimo 1)
        int cantidad = 1 + rnd.nextInt(maxToppingsPedido);

        for (int i = 0; i < cantidad && i < totalOpciones; i++) {
            // Saca un topping al azar de la lista (asi no se repite)
            int posicion = rnd.nextInt(opciones.size());
            String nombre = opciones.remove(posicion);

            // Decide cuantas porciones pide de ese topping (entre 1 y su maximo)
            Topping muestra = crearTopping(nombre);
            int porciones = 1 + rnd.nextInt(muestra.getMaxServir());
            for (int p = 0; p < porciones; p++) {
                objetivo.agregarTopping(crearTopping(nombre));
            }
        }
        return objetivo;
    }

    // Crea el topping correcto segun su nombre: liquido si esta en la lista
    // de liquidos, y si no, solido
    private Topping crearTopping(String nombre) {
        for (String liquido : LIQUIDOS) {
            if (liquido.equals(nombre)) {
                return new ToppingLiquido(nombre);
            }
        }
        return new ToppingSolido(nombre);
    }

    // Empieza un postre nuevo y vacio
    public void preparaPostre() {
        this.postreEnPreparacion = new Postre();
    }

    // Pone la base al postre que se esta armando
    public void agregarBase(Base base) {
        postreEnPreparacion.agregarBase(base);
    }

    // Agrega un topping al postre que se esta armando.
    // Devuelve false si ya llego al maximo de ese topping
    public boolean agregarTopping(Topping topping) {
        return postreEnPreparacion.agregarTopping(topping);
    }

    // Borra lo que se habia armado y empieza de cero
    public void limpiarPreparacion() {
        preparaPostre();
    }

    // Sirve el postre, lo compara con lo que pidio el cliente y suma los puntos
    public void servirYEvaluar() {
        postreEnPreparacion.servir();

        // Que tan parecido quedo (de 0.0 a 1.0)
        Postre pedido = clienteEnTurno().getPostre();
        double precision = postreEnPreparacion.equivale(pedido);

        // Puntos = 100 por el parecido por el multiplicador de la dificultad
        int puntos = (int) Math.round(100 * precision * multiplicadorPuntos);
        ultimoPuntaje = puntos;
        puntaje = puntaje + puntos;

        // Pasa al siguiente cliente
        clienteActual++;
        if (!hayMasClientes()) {
            juegoTerminado = true;
        } else {
            preparaPostre();
        }
    }

    // Dice si todavia quedan clientes por atender
    public boolean hayMasClientes() {
        return clienteActual < clientes.size();
    }

    public int getDificultad() {
        return dificultad;
    }

    public int getMaxToppingsPedido() {
        return maxToppingsPedido;
    }

    public double getMultiplicadorPuntos() {
        return multiplicadorPuntos;
    }

    public int getNumClientes() {
        return numClientes;
    }

    public String[] getNombres() {
        return nombres;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    // Devuelve la posicion del cliente que se esta atendiendo (empieza en 0)
    public int getClienteActual() {
        return clienteActual;
    }

    // Devuelve el cliente que se esta atendiendo (o null si ya no quedan)
    public Cliente clienteEnTurno() {
        if (!hayMasClientes()) {
            return null;
        }
        return clientes.get(clienteActual);
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getUltimoPuntaje() {
        return ultimoPuntaje;
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public Postre getPostreEnPreparacion() {
        return postreEnPreparacion;
    }
}
