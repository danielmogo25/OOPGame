/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author danielmogollon
 */
public class ToppingSolido extends Topping {

    // Llama al constructor de Topping con maximo 3 porciones
    public ToppingSolido(String nombre) {
        super(nombre, 3);
    }

    @Override
    public void servir() {
        // Aqui no hace falta hacer nada
    }
}