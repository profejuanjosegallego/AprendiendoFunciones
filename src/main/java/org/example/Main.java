package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Digite un numero para calcular factorial: ");
        int numeroFactorial = leer.nextInt();
        int resultadoFactorial = calcularFactorial(numeroFactorial);
        System.out.println("Factorial de " + numeroFactorial + ": " + resultadoFactorial);
        System.out.println();

        System.out.print("Digite un numero para verificar si es primo: ");
        int numeroPrimo = leer.nextInt();
        boolean esPrimoResult = esPrimo(numeroPrimo);
        System.out.println("¿" + numeroPrimo + " es primo?: " + esPrimoResult);
        System.out.println();

    }

    public static int calcularFactorial(int numero) {
        if (numero < 0) {
            return -1;
        }
        int resultado = 1;
        for (int contador = 1; contador <= numero; contador++) {
            resultado = resultado * contador;
        }
        return resultado;
    }

    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }
        for (int divisor = 3; divisor * divisor <= numero; divisor += 2) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }

}


