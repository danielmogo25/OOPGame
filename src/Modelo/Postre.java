package Modelo;

import java.util.ArrayList;
import java.util.List;

// Un postre tiene una base y una lista de toppings encima.
public class Postre {

    private Base base;
    private List<Topping> toppings;

    // Crea un postre vacio (sin base y sin toppings)
    public Postre() {
        this.toppings = new ArrayList<>();
    }

    // Pone la base del postre (si ya habia una, la cambia)
    public void agregarBase(Base base) {
        this.base = base;
    }

    // Agrega una porcion de un topping.
    // Si el topping ya esta en el postre, le suma una porcion mas.
    // Si no esta, lo agrega nuevo.
    // Devuelve true si se pudo y false si ya llego al maximo.
    public boolean agregarTopping(Topping t) {
        // Primero miramos si ese topping ya esta en el postre
        for (Topping existente : toppings) {
            if (existente.getNombre().equals(t.getNombre())) {
                return existente.solicitar();
            }
        }

        // Si no estaba, lo agregamos como nuevo
        if (!t.solicitar()) {
            return false;
        }
        toppings.add(t);
        return true;
    }

    // Sirve el postre: sirve la base y despues cada topping
    public void servir() {
        if (base != null) {
            base.servir();
        }
        for (Topping t : toppings) {
            t.servir();
        }
    }

    // Deja el postre vacio otra vez
    public void reiniciar() {
        if (base != null) {
            base.reiniciar();
        }
        toppings.clear();
    }

    // Arma un texto que muestra la base y los toppings del postre
    public String descripcion() {
        String texto = "Base: ";
        if (base != null) {
            texto = texto + base.getNombre();
        } else {
            texto = texto + "(sin base)";
        }
        texto = texto + "\n";

        if (toppings.isEmpty()) {
            texto = texto + "   (sin toppings)\n";
        } else {
            for (Topping t : toppings) {
                texto = texto + "   + " + t.getNombre() + " x" + t.getPorcionesServidas() + "\n";
            }
        }
        return texto;
    }

    // Compara este postre con el que pidio el cliente.
    // Devuelve un numero entre 0.0 (nada parecido) y 1.0 (igual).
    public double equivale(Postre pedido) {
        double puntos = 0;
        double total = 1; // la base cuenta como 1

        // 1) Revisar la base: si es la misma, suma 1 punto
        if (base != null && pedido.getBase() != null
                && base.getNombre().equals(pedido.getBase().getNombre())) {
            puntos = puntos + 1;
        }

        // 2) Revisar cada topping que pidio el cliente
        for (Topping objetivo : pedido.getToppings()) {
            total = total + 1;
            Topping mio = buscar(objetivo.getNombre());

            // Si lo puse, mas puntos mientras mas cerca este de la cantidad pedida
            if (mio != null) {
                int esperado = objetivo.getPorcionesServidas();
                int real = mio.getPorcionesServidas();
                if (esperado > 0) {
                    int diferencia = esperado - real;
                    if (diferencia < 0) {
                        diferencia = -diferencia;
                    }
                    double razon = 1.0 - diferencia / (double) esperado;
                    if (razon > 0) {
                        puntos = puntos + razon;
                    }
                }
            }
        }

        // 3) Si puse toppings que no pidieron, resta medio punto por cada uno
        for (Topping mio : toppings) {
            if (pedido.buscar(mio.getNombre()) == null) {
                puntos = puntos - 0.5;
            }
        }

        // 4) El resultado es puntos entre total, y se deja entre 0 y 1
        double resultado = puntos / total;
        if (resultado < 0) {
            resultado = 0;
        }
        if (resultado > 1) {
            resultado = 1;
        }
        return resultado;
    }

    // Busca un topping por su nombre. Si no lo encuentra devuelve null
    private Topping buscar(String nombre) {
        for (Topping t : toppings) {
            if (t.getNombre().equals(nombre)) {
                return t;
            }
        }
        return null;
    }

    // Devuelve la base del postre
    public Base getBase() {
        return base;
    }

    // Devuelve la lista de toppings del postre
    public List<Topping> getToppings() {
        return toppings;
    }

    public int cantidadTopping(String nombre) {
       Topping t = buscar(nombre);

    if (t == null) {
        return 0;
    }

    return t.getPorcionesServidas();
    }
}
