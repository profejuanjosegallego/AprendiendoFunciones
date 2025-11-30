package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        //simulando para pedir datos
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = leer.nextInt();
        leer.nextLine();

        System.out.print("Ingrese un texto: ");
        String texto = leer.nextLine();

        System.out.print("Ingrese contraseña: ");
        String contrasena = leer.nextLine();

        System.out.print("Ingrese sus nombres: ");
        String nombres = leer.nextLine();

        System.out.print("Ingrese sus apellidos: ");
        String apellidos = leer.nextLine();

        System.out.print("Ingrese una frase: ");
        String frase = leer.nextLine();

        System.out.print("Ingrese un texto para validar palíndromo: ");
        String textoPalindromo = leer.nextLine();

        System.out.print("Ingrese nombres: ");
        String nombresEntrada = leer.nextLine();

        System.out.print("Ingrese apellidos: ");
        String apellidosEntrada = leer.nextLine();
        // matriz
        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6}
        };
        // arreglo de enteros
        int[] numeros = {5, 10, 3, 8};
        //arreglo predefinido para probar el algoritmo de ordenamiento burbuja sin entrada del usuario
        int[] digitos = {8, 3, 5, 1, 4};
        // arreglo de notas
        int[] notas = {5, 4, 3, 5};
        // otro arreglo
        int[] listaNumeros = {2, 5, 8, 1, 10};
        int limite = 4;
        // arreglo de palabras
        String[] palabras = {"Hola", "Mundo", "Java", "Programación"};
        String palabraBuscada = "java";


        //llamando las funciones
        // llamando a calcular factorial
        int factorial = calcularFactorial(numero);
        //llamando a es primo
        boolean primo= esPrimo(numero);
        // llamando a invertir texto
        String textoInvertido= invertirTexto(texto);
        // llamando a segundo mayor
        int segundoMayor= obtenerSegundoMayor(numeros);
        //llamando  validar contraseña
        boolean valida= validarContrasena(contrasena);
        // llamando formatear NombreCompleto
        String nombreCompleto = formatearNombreCompleto(nombres, apellidos);
        //llamando contarPalabras
        int cantidad = contarPalabras(frase);
        // llamando a esPalindromo
        boolean palindromo = esPalindromo(textoPalindromo);
        // llamando a ordenar burbuja
        ordenarBurbuja(digitos); //funcion void
        // llamando a promedio enteros
        int promedio = promedioEntero(notas);
        //llamando a contar numeros mayores del limite
        int resultado = contarMayoresQueLimite(listaNumeros, limite);
        // llamando a existe la palabra
        boolean existe = existePalabra(palabras, palabraBuscada);
        // llamando a normalizar nombre completo
        String obtenerNombreCompleto = normalizarNombre(nombresEntrada, apellidosEntrada);
        //llamando menu
        mostrarMenu(); //Las funciones void NO se guardan en variables

        //salidas
        System.out.println("Factorial: " + factorial);
        System.out.println("¿Es primo?: " + primo);
        imprimirMatriz(matriz); // //Si una función es void, NO se guarda en variable, con esto se llama y se imprime
        System.out.println("Texto invertido: " + textoInvertido);
        System.out.println("Segundo mayor: " + segundoMayor);
        System.out.println("¿La contraseña es válida?: " + valida);
        System.out.println("Su nombre completo es: " + nombreCompleto);
        System.out.println("Cantidad de palabras: " + cantidad);
        System.out.println("El texto es palindromo? " + palindromo);
        System.out.println("Arreglo ordenado: ");
        for (int i = 0; i < digitos.length; i++) { // para que muestre el arreglo ordenado
            System.out.print(digitos[i] + " ");
        }
        System.out.println();
        System.out.println("Promedio entero: " + promedio);
        System.out.println("Cantidad de números mayores que " + limite + ": " + resultado);
        System.out.println("¿Existe la palabra?: " + existe);
        System.out.println("Nombre completo: " + obtenerNombreCompleto);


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
    // 1. Crear una función estática que reciba un arreglo de enteros llamado notas
//    y retorne un int con el promedio de las notas (promedio entero redondeado hacia abajo).
    public static int promedioEntero(int[] notas) {
        if (notas == null || notas.length == 0) {
            return 0;
        }

        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        return suma / notas.length; // promedio entero (redondeado hacia abajo)
    }

// 2. Crear una función estática que reciba un arreglo de enteros llamado numeros
//    y un int limite, y retorne cuántos elementos del arreglo son estrictamente mayores que limite.
    public static int contarMayoresQueLimite(int [] listaNumeros, int limite){
        if (listaNumeros == null || listaNumeros.length == 0) {
            return 0;
        }
        int contador = 0;
        for (int i = 0; i < listaNumeros.length; i++) {
            if (listaNumeros[i] > limite) {
                contador++;
            }
        }
        return contador;
    }
// 3. Crear una función estática que reciba un arreglo de String llamado palabras
//    y un String palabraBuscada, y retorne true si la palabra existe en el arreglo
//    ignorando mayúsculas y minúsculas, de lo contrario retorne false.
    public static boolean existePalabra(String [] palabras, String palabraBuscada){
        if (palabras == null || palabraBuscada == null) {
            return false;
        }
        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].equalsIgnoreCase(palabraBuscada)) {
                return true;
            }
        }
        return false;
    }
// 4. Crear una función estática que reciba dos String: nombres y apellidos,
//    quite espacios sobrantes y retorne un String con el nombre completo donde
//    cada palabra inicia en mayúscula y el resto en minúscula.
    public static String normalizarNombre(String nombresEntrada, String apellidosEntrada){
        if (nombresEntrada == null) {
            nombresEntrada = "";
        }
        if (apellidosEntrada == null) {
            apellidosEntrada = "";
        }
        String texto = (nombresEntrada + " " + apellidosEntrada).trim();
        String[] partes = texto.split("\\s+");

        String resultado = "";
        for (int i = 0; i < partes.length; i++) {
            String palabra = partes[i].toLowerCase();
            String capitalizada = palabra.substring(0, 1).toUpperCase()
                    + palabra.substring(1);
            resultado = resultado + capitalizada + " ";
        }
        return resultado.trim();
    }
// 5. Crear una función estática sin parámetros que imprima en consola un menú de opciones
//    con al menos tres opciones (por ejemplo: 1. Registrar, 2. Listar, 3. Salir).
    public static void mostrarMenu(){
        System.out.println("===== MENÚ DE OPCIONES =====");
        System.out.println("1. Registrar");
        System.out.println("2. Listar");
        System.out.println("3. Salir");
        System.out.println("============================");
    }

}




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


