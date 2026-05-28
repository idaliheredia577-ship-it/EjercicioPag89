package com.mycompany.animales;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // DATOS DEL PERRO
        System.out.println("=== PERRO ===");

        System.out.print("Nombre: ");
        String nombrePerro = sc.nextLine();

        System.out.print("Raza: ");
        String razaPerro = sc.nextLine();

        System.out.print("Fecha nacimiento: ");
        String fechaPerro = sc.nextLine();

        System.out.print("Peso: ");
            float pesoPerro = Float.parseFloat(sc.nextLine());
            sc.nextLine();

        System.out.print("Lugar entrenamiento: ");
        String lugar = sc.nextLine();

        Perro perro = new Perro(
                nombrePerro,
                razaPerro,
                fechaPerro,
                pesoPerro,
                lugar
        );

        // DATOS DEL GATO
        System.out.println("\n=== GATO ===");

        System.out.print("Nombre: ");
        String nombreGato = sc.nextLine();

        System.out.print("Raza: ");
        String razaGato = sc.nextLine();

        System.out.print("Fecha nacimiento: ");
        String fechaGato = sc.nextLine();

        System.out.print("Peso: ");
            float pesoGato = Float.parseFloat(sc.nextLine());

        System.out.print("Altura salto: ");
            double salto = Double.parseDouble(sc.nextLine());

        Gato gato = new Gato(
                nombreGato,
                razaGato,
                fechaGato,
                pesoGato,
                salto
        );

        // RESULTADOS
        System.out.println("\nSONIDO DEL PERRO:");
        perro.comunicarse();

        System.out.println("\nSONIDO DEL GATO:");
        gato.comunicarse();
    }
}