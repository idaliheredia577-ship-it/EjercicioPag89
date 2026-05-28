package com.mycompany.animales;

public class Gato extends Mamifero {

    double alturaSalto;

    public Gato(String nombre,
            String raza,
            String fechaNacimiento,
            float peso,
            double alturaSalto) {

        super(nombre, raza, fechaNacimiento, peso);

        this.alturaSalto = alturaSalto;
    }

    @Override
    public void comunicarse() {

        System.out.println("Miau Miau");
    }
}
