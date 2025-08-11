package org.example;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
 Scanner leerTeclado= new Scanner(System.in);
        String verde="\u001B[32m";
          System.out.println(verde+"Discoteca Perro Negro");
        System.out.println("Bienvenido 🐶");
        System.out.println("********************************************************");

        System.out.println("Gracias por visitarnos, comenzaremos la reserva: ");
        System.out.println("Digita tu documento de identidad:");
        String documento=leerTeclado.nextLine();
        System.out.println("Año de nacimiento:");
        Integer año=leerTeclado.nextInt();
        System.out.println("Mes de nacimiento:");
        Integer mes=leerTeclado.nextInt();
        System.out.println("Dia de naciemiento");
        Integer dia=leerTeclado.nextInt();

        //Programando fechas:
        LocalDate fechaNacimento=LocalDate.of(2006,3,11);
        LocalDate fechaHoy=LocalDate.now();
        Long dias= ChronoUnit.DAYS.between(fechaNacimento,fechaHoy);
        Long meses= ChronoUnit.MONTHS.between(fechaNacimento,fechaHoy);
        Long años= ChronoUnit.YEARS.between(fechaNacimento,fechaHoy);

        System.out.println("Nacio en:"+fechaNacimento);
        System.out.println("Hoy es:"+fechaHoy);
        System.out.println("En mese tiene:"+meses);
        System.out.println("En dias usted tiene:"+dias);
        System.out.println("En años usted tiene:"+años);

    }
    }
