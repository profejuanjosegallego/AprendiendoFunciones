package org.example;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        /// Ejercicio 5//
        System.out.println("Ejercicio 5: Mostrar menu de opciones\n");
        mostrarMenu();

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

        leer.nextLine();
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

        System.out.print("Digite una contrasena para validar: ");
        String contrasena = leer.nextLine();
        boolean contrasenaValida = validarContrasena(contrasena);
        System.out.println("¿Contrasena valida?: " + contrasenaValida);
        System.out.println();

        System.out.print("Digite los nombres: ");
        String nombres = leer.nextLine();
        System.out.print("Digite los apellidos: ");
        String apellidos = leer.nextLine();
        String nombreCompleto = formatearNombreCompleto(nombres, apellidos);
        System.out.println("Nombre formateado: " + nombreCompleto);
        System.out.println();

        System.out.print("Digite un texto para contar palabras: ");
        String textoContar = leer.nextLine();
        int cantidadPalabras = contarPalabras(textoContar);
        System.out.println("Cantidad de palabras: " + cantidadPalabras);
        System.out.println();

        System.out.print("Digite un texto para verificar si es palindromo: ");
        String textoPalindromo = leer.nextLine();
        boolean palindromo = esPalindromo(textoPalindromo);
        System.out.println("¿Es palindromo?: " + palindromo);
        System.out.println();

        System.out.println("Array de ejemplo desorganizado': [64, 34, 25, 12, 22]");
        int[] desordenado = {64, 34, 25, 12, 22};
        ordenarBurbuja(desordenado);
        System.out.print("Array despues de ordenar: ");
        for (int num : desordenado) {
            System.out.print(num + " ");
        }
        System.out.println();


        //Ejercicio 1//
        System.out.println("\nEjercicio 1: Calcular promedio de notas");
        System.out.print("Ingrese la nota 1: ");
        int nota1 = leer.nextInt();
        System.out.print("Ingrese la nota 2: ");
        int nota2 = leer.nextInt();
        System.out.print("Ingrese la nota 3: ");
        int nota3 = leer.nextInt();
        System.out.print("Ingrese la nota 4: ");
        int nota4 = leer.nextInt();
        System.out.print("Ingrese la nota 5: ");
        int nota5 = leer.nextInt();

        int[] notas = {nota1, nota2, nota3, nota4, nota5};
        int promedio = calcularPromedio(notas);
        System.out.println("Promedio de las notas: " + promedio);

        ///Ejercicio 2 //

        System.out.println("\nEjercicio 2: Contar numeros mayores que limite");
        System.out.print("\nIngrese el numero 1: ");
        int num1 = leer.nextInt();
        System.out.print("Ingrese el numero 2: ");
        int num2 = leer.nextInt();
        System.out.print("Ingrese el numero 3: ");
        int num3 = leer.nextInt();
        System.out.print("Ingrese el numero 4: ");
        int num4 = leer.nextInt();
        System.out.print("Ingrese el numero 5: ");
        int num5 = leer.nextInt();

        System.out.print("Ingrese el limite: ");
        int limite = leer.nextInt();
        int[] numeross = {num1, num2, num3, num4, num5};
        int cantidad = contarMayoresQueLimite(numeross, limite);

        System.out.println("Cantidad de numeros mayores que " + limite + ": " + cantidad);

        //Ejercicio 3//
        System.out.println("\nEjercicio 3: Buscar palabra en lista");
        leer.nextLine();
        System.out.print("\nIngrese la palabra 1: ");
        String palabra1 = leer.nextLine();
        System.out.print("Ingrese la palabra 2: ");
        String palabra2 = leer.nextLine();
        System.out.print("Ingrese la palabra 3: ");
        String palabra3 = leer.nextLine();
        System.out.print("Ingrese la palabra 4: ");
        String palabra4 = leer.nextLine();

        System.out.print("Ingrese la palabra a buscar: ");
        String palabraBuscada = leer.nextLine();

        String[] palabras = {palabra1, palabra2, palabra3, palabra4};
        boolean existe = buscarPalabra(palabras, palabraBuscada);

        System.out.println("La palabra existe: " + existe);

//EJERCICO 6//
        System.out.println("\nEjercicio 6: Contar digitos en texto");
        System.out.print("\nIngrese un texto: ");
        String texto = leer.nextLine();
        int cantidadDigitos = contarDigitos(texto);

        System.out.println("Cantidad de digitos: " + cantidadDigitos);
//ejercico 7//
        System.out.println("\nEjercicio 7: Validar cedula");
        System.out.print("\nIngrese la cedula: ");
        String cedula = leer.nextLine();
        System.out.print("Ingrese la longitud esperada: ");
        int longitudEsperada = leer.nextInt();

        boolean cedulaValida = validarCedula(cedula, longitudEsperada);

        System.out.println("Cedula valida: " + cedulaValida);

        // Ejercicio 8 //
        System.out.println("\nEjercicio 8: Encontrar numero mas cercano");

        System.out.print("\nIngrese el numero 1: ");
        int nume1 = leer.nextInt();
        System.out.print("Ingrese el numero 2: ");
        int nume2 = leer.nextInt();
        System.out.print("Ingrese el numero 3: ");
        int nume3 = leer.nextInt();
        System.out.print("Ingrese el numero 4: ");
        int nume4 = leer.nextInt();
        System.out.print("Ingrese el numero 5: ");
        int nume5 = leer.nextInt();

        System.out.print("\nIngrese el numero objetivo: ");
        int objetivo = leer.nextInt();

        int[] numerosss = {num1, num2, num3, num4, num5};
        int masCercano = numeroMasCercano(numeros, objetivo);

        System.out.println("Numero mas cercano a " + objetivo + ": " + masCercano);

        /// Ejercicio 9//
        System.out.println("\nEjercicio 9: Generar saludo por hora");

        System.out.print("\nIngrese la hora (0-23): ");
        int hora = leer.nextInt();
        leer.nextLine();
        System.out.print("Ingrese su nombre: ");
        String nombre = leer.nextLine();

        String saludo = generarSaludo(hora, nombre);

        System.out.println(saludo);

        //EJercicio 10 //
        System.out.println("\nEjercicio 10: Verificar anagramas");

        System.out.print("\nIngrese el primer texto: ");
        String texto1 = leer.nextLine();
        System.out.print("Ingrese el segundo texto: ");
        String texto2 = leer.nextLine();

        boolean sonAnagramas = verificarAnagramas(texto1, texto2);

        System.out.println("Son anagramas: " + sonAnagramas);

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

    public static boolean validarContrasena(String contrasena) {
        if (contrasena == null) {
            return false;
        }
        if (contrasena.length() < 8) {
            return false;
        }
        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneDigito = false;
        for (int indice = 0; indice < contrasena.length(); indice++) {
            char caracter = contrasena.charAt(indice);
            if (Character.isUpperCase(caracter)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(caracter)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(caracter)) {
                tieneDigito = true;
            }
        }
        return tieneMayuscula && tieneMinuscula && tieneDigito;
    }

    public static String formatearNombreCompleto(String nombres, String apellidos) {
        if (nombres == null) {
            nombres = "";
        }
        if (apellidos == null) {
            apellidos = "";
        }
        String nombreLimpio = nombres.trim();
        String apellidoLimpio = apellidos.trim();
        String completo = nombreLimpio + " " + apellidoLimpio;
        return completo.toUpperCase();
    }

    public static int contarPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0;
        }
        String textoLimpio = texto.trim();
        String[] partes = textoLimpio.split("\\s+");
        return partes.length;
    }

    public static boolean esPalindromo(String texto) {
        if (texto == null) {
            return false;
        }
        String limpio = texto.toLowerCase().replace(" ", "");
        int izquierda = 0;
        int derecha = limpio.length() - 1;
        while (izquierda < derecha) {
            if (limpio.charAt(izquierda) != limpio.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }

    public static void ordenarBurbuja(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            return;
        }
        boolean huboIntercambio = true;
        int limite = numeros.length - 1;
        while (huboIntercambio) {
            huboIntercambio = false;
            for (int indice = 0; indice < limite; indice++) {
                if (numeros[indice] > numeros[indice + 1]) {
                    int temporal = numeros[indice];
                    numeros[indice] = numeros[indice + 1];
                    numeros[indice + 1] = temporal;
                    huboIntercambio = true;
                }
            }
            limite--;
        }
    }

    public static int calcularPromedio(int[] notas) {
        if (notas == null || notas.length == 0) {
            return 0;
        }
        int suma = 0;
        for (int nota : notas) {
            suma = suma + nota;
        }
        int promedio = suma / notas.length;
        return promedio;
    }

    public static int contarMayoresQueLimite(int[] numeros, int limite) {
        int contador = 0;
        for (int numero : numeros) {
            if (numero > limite) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    public static boolean buscarPalabra(String[] palabras, String palabraBuscada) {
        for (String palabra : palabras) {
            if (palabra.equalsIgnoreCase(palabraBuscada)) {
                return true;
            }
        }
        return false;

    }



    public static void mostrarMenu() {
        System.out.println("===== MENU =====");
        System.out.println("1. Registrar");
        System.out.println("2. Listar");
        System.out.println("3. Salir");
        System.out.println("================");
        System.out.println();

    }

    public static int contarDigitos(String texto) {
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (Character.isDigit(caracter)) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    public static boolean validarCedula(String cedula, int longitudEsperada) {
        if (cedula.length() != longitudEsperada) {
            return false;
        }
        for (int i = 0; i < cedula.length(); i++) {
            if (!Character.isDigit(cedula.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int numeroMasCercano(int[] numeros, int objetivo) {
        int masCercano = numeros[0];
        int menorDiferencia = Math.abs(numeros[0] - objetivo);

        for (int i = 1; i < numeros.length; i++) {
            int diferencia = Math.abs(numeros[i] - objetivo);
            if (diferencia < menorDiferencia) {
                menorDiferencia = diferencia;
                masCercano = numeros[i];
            }
        }
        return masCercano;
    }

    public static String generarSaludo(int hora, String nombre) {
        String saludo = "";
        if (hora >= 0 && hora <= 11) {
            saludo = "Buenos dias";
        } else if (hora >= 12 && hora <= 17) {
            saludo = "Buenas tardes";
        } else if (hora >= 18 && hora <= 23) {
            saludo = "Buenas noches";
        }
        return saludo + " " + nombre;
    }

    public static boolean verificarAnagramas(String texto1, String texto2) {
        String limpio1 = texto1.toLowerCase().replace(" ", "");
        String limpio2 = texto2.toLowerCase().replace(" ", "");

        if (limpio1.length() != limpio2.length()) {
            return false;
        }

        char[] caracteres1 = limpio1.toCharArray();
        char[] caracteres2 = limpio2.toCharArray();

        Arrays.sort(caracteres1);
        Arrays.sort(caracteres2);

        return Arrays.equals(caracteres1, caracteres2);
    }
}





