package com.mycompany.animales;

public class Mamifero {

    String nombre;
    String raza;
    String fechaNacimiento;
    float peso;

    // Constructor
    public Mamifero(String nombre, String raza,
                    String fechaNacimiento, float peso) {

        this.nombre = nombre;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    // Método comer
    public void comer() {

        System.out.println(nombre + " esta comiendo");
    }

    // Método comunicarse
    public void comunicarse() {

        System.out.println("El mamifero se comunica");
    }

    // Método finalize
    @Override
    protected void finalize() throws Throwable {

        System.out.println("Objeto destruido");
    }
}