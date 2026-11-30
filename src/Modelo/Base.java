/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author danielmogollon
 */
public class Base {

    public String nombre;

    // Dice si la base ya fue servida o no
    public boolean servida;

    // Crea una base con su nombre. Al principio no esta servida
    public Base(String nombre) {
        this.nombre = nombre;
        this.servida = false;
    }

    // Marca la base como servida
    public void servir() {
        this.servida = true;
    }

    // Marca la base como no servida otra vez
    public void reiniciar() {
        this.servida = false;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isServida() {
        return servida;
    }
}
