package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================");
        System.out.println("Llamado de primera función");
        System.out.println("==========================");

        System.out.print("\nIngrese el numero para saber su factorial: ");
        int numeroFactorial = scanner.nextInt();

        System.out.println("Su número en factorial es: " + calcularFactorial(numeroFactorial));

        System.out.println("\n==========================");
        System.out.println("Llamado de segunda función");
        System.out.println("==========================");

        System.out.print("\nIngrese el numero para saber si es primo: ");
        int numeroPrimo = scanner.nextInt();

        System.out.println("Es número primo: " + esPrimo(numeroPrimo));

        System.out.println("\n==========================");
        System.out.println("Llamado de tercera función");
        System.out.println("==========================");

        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("\nLa matriz es: ");
        imprimirMatriz(matriz);

        System.out.println("\n==========================");
        System.out.println("Llamado de cuarta función");
        System.out.println("==========================");

        System.out.print("\nIngrese un texto para invertir: ");
        scanner.nextLine();
        String textoOriginal = scanner.nextLine();

        System.out.println("El texto invertido es: " + invertirTexto(textoOriginal));

        System.out.println("\n==========================");
        System.out.println("Llamado de quinta función");
        System.out.println("==========================");

        System.out.print("\nIngrese cuántos números tendrá el arreglo: ");
        int cantidad = scanner.nextInt();

        int[] numeros = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el siguiente número: ");
            numeros[i] = scanner.nextInt();
        }

        int segundo = obtenerSegundoMayor(numeros);
        System.out.println("El segundo número mayor es: " + segundo);

        System.out.println("\n==========================");
        System.out.println("Llamado de sexta función");
        System.out.println("==========================");

        scanner.nextLine();

        System.out.print("\nIngrese una contraseña para validarla: ");
        String contrasena = scanner.nextLine();

        System.out.println("¿La contraseña es válida?: " + validarContrasena(contrasena));

        System.out.println("\n==========================");
        System.out.println("Llamado de séptima función");
        System.out.println("==========================");

        System.out.print("\nIngrese sus nombres: ");
        String nombres = scanner.nextLine();

        System.out.print("Ingrese sus apellidos: ");
        String apellidos = scanner.nextLine();

        System.out.println("Su nombre completo formateado es: " + formatearNombreCompleto(nombres,apellidos));

        System.out.println("\n==========================");
        System.out.println("Llamado de octava función");
        System.out.println("==========================");

        System.out.print("\nIngrese un texto para contar sus palabras: ");
        String texto = scanner.nextLine();

        System.out.println("La cantidad de palabras es: " + contarPalabras(texto));

        System.out.println("\n==========================");
        System.out.println("Llamado de novena función");
        System.out.println("==========================");

        System.out.print("\nIngrese un texto para verificar si es palíndromo: ");
        String textoPalindromo = scanner.nextLine();

        System.out.println("¿El texto es palíndromo?: " + esPalindromo(textoPalindromo));

        System.out.println("\n==========================");
        System.out.println("Llamado de décima función");
        System.out.println("==========================");

        System.out.print("\n¿Cuántos números quiere ingresar para ordenar?: ");
        int cantidadNumeros = scanner.nextInt();

        int[] numerosOrdenar = new int[cantidadNumeros];

        for (int i = 0; i < cantidadNumeros; i++) {
            System.out.print("Ingrese el siguiente número: ");
            numerosOrdenar[i] = scanner.nextInt();
        }

        ordenarBurbuja(numerosOrdenar);

        System.out.print("Arreglo ordenado: ");
        for (int i = 0; i < numerosOrdenar.length; i++) {
            System.out.print(numerosOrdenar[i] + " ");
        }

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 11");
        System.out.println("==========================");

        System.out.print("\nCuantas notas son: ");
        int cantidadNotas = scanner.nextInt();

        int[] notas = new int[cantidadNotas];

        for (int i = 0; i < cantidadNotas; i++) {
            System.out.print("Ingrese la siguiente nota: ");
            notas[i] = scanner.nextInt();
        }

        System.out.println("El promedio de notas es: " + promediarNotas(notas));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 12");
        System.out.println("==========================");

        System.out.print("Ingrese cual va a ser el número limite: ");
        int limite = scanner.nextInt();

        System.out.print("\nCuantos números desea ingresar: ");
        int cantidadNumerosLimite = scanner.nextInt();

        int[] numerosLimite = new int[cantidadNumerosLimite];

        for (int i = 0; i < cantidadNumerosLimite; i++) {
            System.out.print("Ingrese el siguiente número: ");
            numerosLimite[i] = scanner.nextInt();
        }

        System.out.println("La cantidad de números que sobrepasaron el limite es: " + contarCuantosPasaronElLimite(numerosLimite,limite));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 13");
        System.out.println("==========================");

        System.out.print("\nCuantas palabras tendra el arreglo: ");
        int cantidadPalabras = scanner.nextInt();
        scanner.nextLine();

        String[] palabras = new String[cantidadPalabras];

        for (int i = 0; i < cantidadPalabras; i++) {
            System.out.print("Ingrese una palabra: ");
            palabras[i] = scanner.nextLine();
        }

        System.out.print("Ingrese la palabra buscada: ");
        String palabraBuscada = scanner.nextLine();

        System.out.println("¿Esta su palabra en el arreglo?: " + buscarPalabra(palabras,palabraBuscada));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 14");
        System.out.println("==========================");

        System.out.print("\nIngrese sus nombres: ");
        String nombresDos = scanner.nextLine();
        System.out.print("Ingrese sus apellidos: ");
        String apellidosDos = scanner.nextLine();
        System.out.print("Aqui esta su nombre: " + corregirNombre(nombresDos,apellidosDos));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 15");
        System.out.println("==========================");

        System.out.println("");

        imprimirMenu();

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 16");
        System.out.println("==========================");

        System.out.print("\nIngrese un texto para contar sus números: ");
        String textoConNumeros = scanner.nextLine();

        System.out.println("La cantidad de números en su texto es de: " + contarNumeros(textoConNumeros));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 17");
        System.out.println("==========================");

        System.out.print("\nCuantos digitos tendra la cédula: ");
        int digitosCedula = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Ingrese su cédula: ");
        String cedula = scanner.nextLine();

        System.out.println("¿Es su cédula valida? " + validarCedula(cedula,digitosCedula));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 18");
        System.out.println("==========================");

        System.out.print("\nIngrese la cantidad de números que tendra el arreglo: ");
        int cantidadNumerosArreglo = scanner.nextInt();

        int[] numerosArreglo = new int[cantidadNumerosArreglo];

        for (int i = 0; i < cantidadNumerosArreglo; i++) {
            System.out.print("Ingrese el siguiente número: ");
            numerosArreglo[i] = scanner.nextInt();
        }

        System.out.print("Ingrese el número objetivo para encontrar al más cercano: ");
        int objetivo = scanner.nextInt();

        System.out.println("El número mas cercano a " + objetivo + " es: " + encontrarNumeroMasCercano(numerosArreglo,objetivo));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 19");
        System.out.println("==========================");

        scanner.nextLine();

        System.out.print("\nIngrese su nombre: ");
        String nombreTres = scanner.nextLine();

        System.out.print("Ingrese la hora actual: ");
        int hora = scanner.nextInt();

        System.out.println(saludarSegunHora(hora,nombreTres));

        System.out.println("\n==========================");
        System.out.println("Llamado de la función 20");
        System.out.println("==========================");

        scanner.nextLine();

        System.out.print("\nIngrese el primer texto: ");
        String texto1 = scanner.nextLine();

        System.out.print("Ingrese el segundo texto: ");
        String texto2 = scanner.nextLine();

        System.out.println("¿Son anagramas? " + validarAnagramas(texto1,texto2));
    }


    //FABRICA DE FUNCIONES 🛞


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

    public static int promediarNotas(int[] notas) {
        int definitiva = 0;
        int sumaNotas=0;
        for (int i = 0; i < notas.length; i++) {
            sumaNotas = sumaNotas + notas[i];

        }
        definitiva = sumaNotas/notas.length;
        return definitiva;

    }

    public static int contarCuantosPasaronElLimite(int[] numeros,int limite) {
        int contadorPasaronLimite = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i]>limite) {
                contadorPasaronLimite++;
            }

        }
        return contadorPasaronLimite;
    }

    public static boolean buscarPalabra(String[] palabras, String palabraBuscada) {
        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].equalsIgnoreCase(palabraBuscada)) {
                return true;
            }
        }
        return false;
    }

    public static String corregirNombre(String nombres, String apellidos) {
        String completo = (nombres + " " + apellidos).trim().toLowerCase();
        String[] partes = completo.split("\\s+");
        String resultado = "";

        for (int i = 0; i < partes.length; i++) {
            String p = partes[i];
            resultado += Character.toUpperCase(p.charAt(0)) + p.substring(1);
            if (i < partes.length - 1) {
                resultado += " ";
            }
        }

        return resultado;
    }

    public static void imprimirMenu() {
        System.out.println("===== MENÚ PRINCIPAL =====");
        System.out.println("1. Registrar");
        System.out.println("2. Listar");
        System.out.println("3. Salir");
    }

    public static int contarNumeros(String texto) {
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);

            if (caracter >= '0' && caracter <= '9') {
                contador++;
            }
        }

        return contador;
    }

    public static boolean validarCedula(String cedula, int digitosCedula) {

        if (cedula.length() != digitosCedula) {
            return false;
        }

        for (int i = 0; i < cedula.length(); i++) {
            char digito = cedula.charAt(i);

            if (digito < '0' || digito > '9') {
                return false;
            }
        }

        return true;
    }

    public static int encontrarNumeroMasCercano(int[] numeros, int objetivo) {

        if (numeros.length == 0) {
            return Integer.MIN_VALUE;
        }

        int masCercano = numeros[0];
        int menorDiferencia = Math.abs(numeros[0] - objetivo);

        for (int i = 1; i < numeros.length; i++) {
            int diferenciaActual = Math.abs(numeros[i] - objetivo);

            if (diferenciaActual < menorDiferencia) {
                menorDiferencia = diferenciaActual;
                masCercano = numeros[i];
            }
        }

        return masCercano;
    }

    public static String saludarSegunHora(int hora, String nombre) {

        if (hora >= 0 && hora <= 11) {
            return "Buenos días " + nombre;
        } else if (hora >= 12 && hora <= 17) {
            return "Buenas tardes " + nombre;
        } else if (hora >= 18 && hora <= 23) {
            return "Buenas noches " + nombre;
        } else {
            return "Hora inválida";
        }
    }

    public static boolean validarAnagramas(String texto1, String texto2) {

        String textoLimpio1 = texto1.toLowerCase().replace(" ", "");
        String textolimpio2 = texto2.toLowerCase().replace(" ", "");

        if (textoLimpio1.length() != textolimpio2.length()) {
            return false;
        }

        for (int i = 0; i < textoLimpio1.length(); i++) {
            char letra = textoLimpio1.charAt(i);

            int posicion = textolimpio2.indexOf(letra);

            if (posicion == -1) {
                return false;
            }

            textolimpio2 = textolimpio2.substring(0, posicion) + textolimpio2.substring(posicion + 1);
        }

        return true;
    }

    // 1. Crear una función estática que reciba un arreglo de enteros llamado notas
//    y retorne un int con el promedio de las notas (promedio entero redondeado hacia abajo).

// 2. Crear una función estática que reciba un arreglo de enteros llamado numeros
//    y un int limite, y retorne cuántos elementos del arreglo son estrictamente mayores que limite.

// 3. Crear una función estática que reciba un arreglo de String llamado palabras
//    y un String palabraBuscada, y retorne true si la palabra existe en el arreglo
//    ignorando mayúsculas y minúsculas, de lo contrario retorne false.

// 4. Crear una función estática que reciba dos String: nombres y apellidos,
//    quite espacios sobrantes y retorne un String con el nombre completo donde
//    cada palabra inicia en mayúscula y el resto en minúscula.

// 5. Crear una función estática sin parámetros que imprima en consola un menú de opciones
//    con al menos tres opciones (por ejemplo: 1. Registrar, 2. Listar, 3. Salir).

// 6. Crear una función estática que reciba un String llamado texto
//    y retorne un int con la cantidad de caracteres numéricos (0–9) que aparecen en ese texto.

// 7. Crear una función estática que reciba un String llamado cedula
//    y un int longitudEsperada, y retorne true si la cédula tiene exactamente esa longitud
//    y todos sus caracteres son dígitos, de lo contrario retorne false.

// 8. Crear una función estática que reciba un arreglo de enteros llamado numeros
//    y un int objetivo, y retorne el número del arreglo cuya diferencia absoluta con
//    objetivo sea la más pequeña. Si el arreglo está vacío, retornar Integer.MIN_VALUE.

// 9. Crear una función estática que reciba un int hora (entre 0 y 23) y un String nombre,
//    y retorne un saludo dependiendo de la hora:
//    0–11: "Buenos días", 12–17: "Buenas tardes", 18–23: "Buenas noches",
//    seguido del nombre (por ejemplo: "Buenos días Juan").

// 10. Crear una función estática que reciba dos String: texto1 y texto2,
//     y retorne true si son anagramas entre sí (tienen las mismas letras con la misma cantidad),
//     ignorando espacios y mayúsculas/minúsculas; de lo contrario retorne false.


}