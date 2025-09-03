package org.example;

import java.util.Scanner;

public class Main {
    //POO - Metodo principal
    public static void main(String[] args) {
        //Java es Multiparadigma
        //1.- Programacion estrucutrada - Imperativa
        //2.- Programacion Funcional
        //3.- Programacion Orientada a Objetos
        int numero;
        //Requiero una Clase para leer del teclado
        Scanner entradaTeclado = new Scanner(System.in);
        System.out.println("Introduzca un numero: ");
        numero = entradaTeclado.nextInt();
        //1.- Saber si es par o impar
        //Con el Residuo 5/2 = 2.5, es impar
        //6/2 = 3.0, el 6 es par
        //10/2 = 5.0, el 10 es par
        if(numero % 2 == 0){
            System.out.println("El numero "+numero+" es par ");
        }else{
            System.out.println("El numero "+numero+" es impar ");
        }
        //2.- Saber si es positivo, negativo o neutro
        //Con base a la recta numerica
        if(numero > 0 ){
            System.out.println("El numero "+numero+" es positivo ");
        }else if(numero < 0 ){
            System.out.println("El numero "+numero+" es negativo ");
        }else{
            System.out.println("El numero "+numero+" es neutro ");
        }
        //3.- Se corresponde con un dia de la semana o no
        //1.- Lunes
        //2.- Martes
        //3.- Miercoles...
        //7.- Domingo
        //Cualquier otro, mostrar el mensaje adecuado - Switch
        switch(numero){
            case 1:System.out.println("El numero se corresponde con Lunes");
            break;
            case 2:System.out.println("El numero se corresponde con Martes");
            break;
            case 3:System.out.println("El numero se corresponde con Miercoles");
            break;
            case 4:System.out.println("El numero se corresponde con Jueves");
            break;
            case 5:System.out.println("El numero se corresponde con Viernes");
            break;
            case 6:System.out.println("El numero se corresponde con Sabado");
            break;
            case 7:System.out.println("El numero se corresponde con Domingo");
            break;
            default:System.out.println("El numero no corresponda a algun dia de la semana");
        }
    }
}