package com.mycompany.animales;

public class Perro extends Mamifero {

    String lugarEntrenamiento;

    public Perro(String nombre,
            String raza,
            String fechaNacimiento,
            float peso,
            String lugarEntrenamiento) {

        super(nombre, raza, fechaNacimiento, peso);

        this.lugarEntrenamiento = lugarEntrenamiento;
    }

    @Override
    public void comunicarse() {

        System.out.println("Guau Guau");
    }
}