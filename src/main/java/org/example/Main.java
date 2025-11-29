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

        System.out.println("Imprimiendo una matriz de ejemplo:");
        int[][] matriz = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        imprimirMatriz(matriz);
        System.out.println();

        leer.nextLine(); // Limpiar buffer
        System.out.print("Digite un texto para invertir: ");
        String textoInvertir = leer.nextLine();
        String textoInvertido = invertirTexto(textoInvertir);
        System.out.println("Texto invertido: " + textoInvertido);
        System.out.println();

        System.out.println("Array de ejemplo: [5, 3, 8, 1, 9, 2]");
        int[] numeros = {5, 3, 8, 1, 9, 2};
        int segundoMayor = obtenerSegundoMayor(numeros);
        System.out.println("Segundo mayor: " + segundoMayor);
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

    public static void imprimirMatriz(int[][] matriz) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                System.out.print(matriz[fila][columna] + " ");
            }
            System.out.println();
        }
    }

    public static String invertirTexto(String texto) {
        String invertido = "";
        for (int indice = texto.length() - 1; indice >= 0; indice--) {
            invertido = invertido + texto.charAt(indice);
        }
        return invertido;
    }

    public static int obtenerSegundoMayor(int[] numeros) {
        if (numeros == null || numeros.length < 2) {
            return Integer.MIN_VALUE;
        }
        int mayor = Integer.MIN_VALUE;
        int segundoMayor = Integer.MIN_VALUE;
        for (int indice = 0; indice < numeros.length; indice++) {
            int valor = numeros[indice];
            if (valor > mayor) {
                segundoMayor = mayor;
                mayor = valor;
            } else if (valor > segundoMayor && valor != mayor) {
                segundoMayor = valor;
            }
        }
        return segundoMayor;
    }
}


