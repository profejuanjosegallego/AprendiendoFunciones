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

    }
        public static int calcularFactorial ( int numero){
            if (numero < 0) {
                return -1;
            }
            int resultado = 1;
            for (int contador = 1; contador <= numero; contador++) {
                resultado = resultado * contador;
            }
            return resultado;
        }

    }


