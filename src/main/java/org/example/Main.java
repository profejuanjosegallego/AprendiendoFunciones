package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leerTeclado = new Scanner(System.in);
        String redColor = "\u001B[31m";
        String greenColor = "\u001B[32m";
        String yellowColor = "\u001B[33m";
        String blueColor = "\u001B[34m";
        String purpleColor = "\u001B[35m";
        String whiteColor = "\u001B[37m";
        System.out.println( greenColor + "¡FABRICA DE FUNCIONES!");

        System.out.println(blueColor + "***************************************************************************");

        int cantidad;
       /* Integer numero;
        //LLAMADO DE FUNCIONES
        //1°
        while (true){
            System.out.print(blueColor + "Ingrese un numero para calcular el Factorial: " + whiteColor);
            numero = leerTeclado.nextInt();
            Integer resultado = calcularFactorial(numero);
            //SALIDAS
            if (resultado == -1){
                System.out.println(redColor + "No se puede calcular el Factorial de un numero negativo, ingrese un numero valido nuevamente");
            } else {
                System.out.println("El Factorial del numero " + numero + " es: " + yellowColor + resultado);
                break;
            }
        }

        System.out.println(blueColor + "***************************************************************************");

        //2°
        while (true){
            System.out.print(blueColor + "Ingrese un numero para validar si es primo " + whiteColor);
            numero = leerTeclado.nextInt();
            Boolean resultado = esPrimo(numero);
            //SALIDAS
            if (resultado){
                System.out.println("El numero " + numero + " es primo.");
                break;
            }else {
                System.out.println(redColor + "El numero " + numero + " no es primo, ingrese otro nuevamente.\n");
            }
        }

        System.out.println(blueColor + "***************************************************************************");

        //3°
        System.out.print(blueColor + "Ingrese el número de filas: " + whiteColor);
        int filas = leerTeclado.nextInt();

        System.out.print(blueColor + "Ingrese el número de columnas: " + whiteColor);
        int columnas = leerTeclado.nextInt();

        int[][] matriz = new int[filas][columnas];

        System.out.println(yellowColor + "\nIngrese los valores de la matriz separados por espacios:\n" + whiteColor);

        for (int f = 0; f < filas; f++) {
            System.out.print(blueColor + "Fila " + f + ": " + whiteColor);
            for (int c = 0; c < columnas; c++) {
                matriz[f][c] = leerTeclado.nextInt();
            }
        }
        System.out.println("\n" + greenColor + "La matriz organizada es:\n" + whiteColor);
        imprimirMatriz(matriz);

        System.out.println(blueColor + "***************************************************************************");

        //4°
        leerTeclado.nextLine();

        System.out.print("\n" + blueColor + "Ingrese un texto: ");
        String texto = leerTeclado.nextLine();

        String resultado = invertirTexto(texto);

        System.out.println(purpleColor + "Texto invertido: " + resultado);

        System.out.println(blueColor + "***************************************************************************");

        //5°
        while (true) {
            System.out.print("\n" + blueColor + "¿Cuántos números desea ingresar?: " + whiteColor);
            int cantidad = leerTeclado.nextInt();

            if (cantidad < 2) {
                System.out.println(redColor + "Debe ingresar al menos dos números para calcular el segundo mayor.\n");
                continue;
            }

            int[] numeros = new int[cantidad];
            System.out.println(yellowColor + "\nIngrese los " + cantidad + " números:" + whiteColor);
            for (int i = 0; i < cantidad; i++) {
                System.out.print(blueColor + "Número " + (i + 1) + ": " + whiteColor);
                numeros[i] = leerTeclado.nextInt();
            }

            int segundoMayor = obtenerSegundoMayor(numeros);
            System.out.println(purpleColor + "\nEl segundo número mayor es: " + yellowColor + segundoMayor + "\n");
            break;
        }

        System.out.println(blueColor + "***************************************************************************");

        //6°
        leerTeclado.nextLine(); // limpiar buffer antes de leer texto

        while (true) {
            System.out.print(blueColor + "Ingrese una contraseña para validar: " + whiteColor);
            String contrasena = leerTeclado.nextLine();

            boolean esValida = validarContrasena(contrasena);

            if (esValida) {
                System.out.println(greenColor + "Contraseña válida: cumple con los requisitos de seguridad.\n");
                break;
            } else {
                System.out.println(redColor + "Contraseña inválida. Debe tener:\n" +
                        "- Al menos 8 caracteres\n" +
                        "- Una letra mayúscula\n" +
                        "- Una letra minúscula\n" +
                        "- Un número\n");
            }
        }

        System.out.println(blueColor + "***************************************************************************");

        //7°
        while (true) {
            System.out.print(blueColor + "Ingrese sus nombres: " + whiteColor);
            String nombres = leerTeclado.nextLine();

            System.out.print(blueColor + "Ingrese sus apellidos: " + whiteColor);
            String apellidos = leerTeclado.nextLine();

            String nombreFormateado = formatearNombreCompleto(nombres, apellidos);

            if (nombres.trim().isEmpty() || apellidos.trim().isEmpty()) {
                System.out.println(redColor + "Debe ingresar tanto nombres como apellidos válidos.\n");
                continue;
            }
            if (nombreFormateado.trim().isEmpty()) {
                System.out.println(redColor + "Debe ingresar al menos un nombre y un apellido válidos.\n");
                continue;
            }
            System.out.println(purpleColor + "Nombre completo formateado: " + yellowColor + nombreFormateado + "\n");
            break;
        }

        System.out.println(blueColor + "***************************************************************************");

        //8°
        while (true) {
            System.out.print(blueColor + "Ingrese un texto para contar sus palabras: " + whiteColor);
            String textoEntrada = leerTeclado.nextLine();

            int cantidadPalabras = contarPalabras(textoEntrada);

            if (cantidadPalabras == 0) {
                System.out.println(redColor + "El texto no contiene palabras válidas, intente nuevamente.\n");
                continue;
            }

            System.out.println(purpleColor + "El texto contiene: " + yellowColor + cantidadPalabras + purpleColor + " palabra(s).\n");
            break;
        }

        System.out.println(blueColor + "***************************************************************************");

        //9°
        while (true) {
            System.out.print(blueColor + "Ingrese una palabra o frase para validar si es palíndromo: " + whiteColor);
            String textoPalindromo = leerTeclado.nextLine();

            if (textoPalindromo.trim().isEmpty()) {
                System.out.println(redColor + "El texto no puede estar vacío. Intente nuevamente.\n");
                continue;
            }

            boolean resultadoPalindromo = esPalindromo(textoPalindromo);

            if (resultadoPalindromo) {
                System.out.println(greenColor + "'" + textoPalindromo + "' es un palíndromo.\n");
                break;
            } else {
                System.out.println(redColor + "'" + textoPalindromo + "' no es un palíndromo. Intente con otra palabra o frase.\n");
            }
        }

        System.out.println(blueColor + "***************************************************************************");

        //10°
        while (true) {
            System.out.print(blueColor + "¿Cuántos números desea ordenar?: " + whiteColor);
            int cantidad = leerTeclado.nextInt();

            if (cantidad <= 0) {
                System.out.println(redColor + "Debe ingresar una cantidad positiva de números.\n");
                continue;
            }

            int[] numeros = new int[cantidad];
            System.out.println(yellowColor + "\nIngrese los " + cantidad + " números:" + whiteColor);
            for (int i = 0; i < cantidad; i++) {
                System.out.print(blueColor + "Número " + (i + 1) + ": " + whiteColor);
                numeros[i] = leerTeclado.nextInt();
            }
            ordenarBurbuja(numeros);
            System.out.println(purpleColor + "\nNúmeros ordenados de menor a mayor:" + whiteColor);
            for (int num : numeros) {
                System.out.print(yellowColor + num + " ");
            }
            System.out.println("\n");
            break;
        }*/

        System.out.println(blueColor + "***************************************************************************");

        //NUEVAS FUNCIONES

        //1°
        while (true) {
            System.out.print(blueColor + "¿Cuántas notas desea ingresar?: " + whiteColor);
            if (leerTeclado.hasNextInt()) {
                cantidad = leerTeclado.nextInt();
                if (cantidad > 0) break;

                System.out.println(redColor + "Debe ingresar una cantidad positiva.\n" + whiteColor);
            } else {
                System.out.println(redColor + "Error: debe ingresar un número entero.\n" + whiteColor);
                leerTeclado.next(); // eliminar texto inválido
            }
        }
        int[] notas = new int[cantidad];
        System.out.println(yellowColor + "Ingrese las " + cantidad + " notas" + whiteColor);
        for (int i = 0; i < cantidad; i++) {
            while (true) {
                System.out.print(blueColor + "Nota " + (i + 1) + ": " + whiteColor);
                if (leerTeclado.hasNextInt()) {
                    notas[i] = leerTeclado.nextInt();
                    break;
                } else {
                    System.out.println(redColor + "Error: debe ingresar un número entero.\n" + whiteColor);
                    leerTeclado.next(); // limpiar basura del buffer
                }
            }
        }
        int promedio = promedioNotas(notas);
        System.out.println(greenColor + "\nEl promedio de las notas es: " + yellowColor + promedio + whiteColor);

        System.out.println(blueColor + "***************************************************************************");

        //2°
        while (true) {
            System.out.print(blueColor + "\n¿Cuántos números desea ingresar?: " + whiteColor);
            if (leerTeclado.hasNextInt()) {
                cantidad = leerTeclado.nextInt();
                if (cantidad > 0) break;
                System.out.println(redColor + "Debe ingresar una cantidad positiva.\n" + whiteColor);
            } else {
                System.out.println(redColor + "Error: debe ingresar un número entero.\n" + whiteColor);
                leerTeclado.next();
            }
        }
        int[] numeros = new int[cantidad];
        System.out.println(yellowColor + "\nIngrese los " + cantidad + " números:" + whiteColor);

        for (int i = 0; i < cantidad; i++) {
            while (true) {
                System.out.print(blueColor + "Número " + (i + 1) + ": " + whiteColor);
                if (leerTeclado.hasNextInt()) {
                    numeros[i] = leerTeclado.nextInt();
                    break;
                } else {
                    System.out.println(redColor + "Error: debe ingresar un número entero.\n" + whiteColor);
                    leerTeclado.next();
                }
            }
        }
        int limite;
        while (true) {
            System.out.print(purpleColor + "Ingrese el límite: " + whiteColor);
            if (leerTeclado.hasNextInt()) {
                limite = leerTeclado.nextInt();
                break;
            } else {
                System.out.println(redColor + "Error: debe ingresar un número entero.\n" + whiteColor);
                leerTeclado.next();
            }
        }
        int resultado = contarMayoresQue(numeros, limite);

        System.out.println(greenColor + "\nCantidad de números mayores que " + limite + ": " + yellowColor + resultado + whiteColor);

        System.out.println(blueColor + "***************************************************************************");

        //3°
        while (true) {
            System.out.print(blueColor + "¿Cuántas palabras desea ingresar?: " + whiteColor);
            if (leerTeclado.hasNextInt()) {
                cantidad = leerTeclado.nextInt();
                leerTeclado.nextLine(); // limpiar salto de línea
                if (cantidad > 0) break;
                System.out.println(redColor + "Debe ingresar una cantidad positiva.\n" + whiteColor);
            } else {
                System.out.println(redColor + "Error: debe ingresar un número entero.\n" + whiteColor);
                leerTeclado.next();
            }
        }
        String[] palabras = new String[cantidad];
        System.out.println(yellowColor + "\nIngrese las " + cantidad + " palabras:" + whiteColor);
        for (int i = 0; i < cantidad; i++) {
            while (true) {
                System.out.print(blueColor + "Palabra " + (i + 1) + ": " + whiteColor);
                String entrada = leerTeclado.nextLine().trim();

                if (!entrada.isEmpty()) {
                    palabras[i] = entrada;
                    break;
                } else {
                    System.out.println(redColor + "Error: la palabra no puede estar vacía.\n" + whiteColor);
                }
            }
        }
        String palabraBuscada;
        while (true) {
            System.out.print(purpleColor + "Ingrese la palabra a buscar: " + whiteColor);
            palabraBuscada = leerTeclado.nextLine().trim();

            if (!palabraBuscada.isEmpty()) break;

            System.out.println(redColor + "Error: la palabra no puede estar vacía.\n" + whiteColor);
        }
        boolean encontrada = buscarPalabra(palabras, palabraBuscada);
        if (encontrada) {
            System.out.println(greenColor + "\n✔ La palabra '" + palabraBuscada
                    + "' SÍ está en el arreglo." + whiteColor);
        } else {
            System.out.println(redColor + "\n✘ La palabra '" + palabraBuscada
                    + "' NO se encuentra en el arreglo." + whiteColor);
        }

        System.out.println(blueColor + "***************************************************************************");

        //4°
        String nombres, apellidos;
        while (true) {
            System.out.print(yellowColor + "Ingrese sus nombres: " + whiteColor);
            nombres = leerTeclado.nextLine().trim();

            if (nombres.isEmpty()) {
                System.out.println(redColor + "Error: Los nombres no pueden estar vacíos." + whiteColor);
            } else {
                break;
            }
        }
        while (true) {
            System.out.print(yellowColor + "Ingrese sus apellidos: " + whiteColor);
            apellidos = leerTeclado.nextLine().trim();

            if (apellidos.isEmpty()) {
                System.out.println(redColor + "Error: Los apellidos no pueden estar vacíos." + whiteColor);
            } else {
                break;
            }
        }
        String nombreCompleto = formatearNombreCompleto(nombres, apellidos);
        System.out.println(greenColor + "\nNombre completo formateado: " + whiteColor + nombreCompleto);

        System.out.println(blueColor + "***************************************************************************");

        //5°
        int opcion = -1;
        while (true) {
            mostrarMenu();
            System.out.print(yellowColor + "Seleccione una opción (1-3): " + whiteColor);
            if (!leerTeclado.hasNextInt()) {
                System.out.println(redColor + "Error: Debe ingresar un número entero válido.\n" + whiteColor);
                leerTeclado.nextLine();
                continue;
            }
            opcion = leerTeclado.nextInt();
            leerTeclado.nextLine(); // limpia buffer
            if (opcion < 1 || opcion > 3) {
                System.out.println(redColor + "Error: Debe ingresar un número entre 1 y 3.\n" + whiteColor);
            } else {
                break;
            }
        }
        System.out.println(greenColor + "\nElegiste la opción: " + opcion + whiteColor);

        System.out.println(blueColor + "***************************************************************************");
    }

    //FABRICA DE FUNCIONES 🛞

   /* // PRIMERA FUNCION: *************************************************************************** //
    public static Integer calcularFactorial(Integer numero) {
        if (numero < 0) {
            return -1;
        }
        Integer resultado = 1;
        for (Integer contador = 1; contador <= numero; contador++) {
            resultado = resultado * contador;
        }
        return resultado;
    }
    // *************************************************************************** //

    // SEGUNDA FUNCION: *************************************************************************** //

    public static boolean esPrimo(Integer numero) {
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }
        for (Integer divisor = 3; divisor * divisor <= numero; divisor += 2) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }
    // *************************************************************************** //

    // TERCERA FUNCION: *************************************************************************** //

    public static void imprimirMatriz(int[][] matriz) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                System.out.print(matriz[fila][columna] + " ");
            }
            System.out.println();
        }
    }
    // *************************************************************************** //

    // CUARTA FUNCION: *************************************************************************** //

    public static String invertirTexto(String texto) {
        String invertido = "";
        for (int indice = texto.length() - 1; indice >= 0; indice--) {
            invertido = invertido + texto.charAt(indice);
        }
        return invertido;
    }
    // *************************************************************************** //

    // QUINTA FUNCION: *************************************************************************** //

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
    // *************************************************************************** //

    // SEXTA FUNCION: *************************************************************************** //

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
    // *************************************************************************** //

    // SEPTIMA FUNCION: *************************************************************************** //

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
    // *************************************************************************** //

    // OCTAVA FUNCION: *************************************************************************** //

    public static int contarPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0;
        }
        String textoLimpio = texto.trim();
        String[] partes = textoLimpio.split("\\s+");
        return partes.length;
    }
    // *************************************************************************** //

    // NOVENA FUNCION: *************************************************************************** //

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
    // *************************************************************************** //

    // DECIMA FUNCION: *************************************************************************** //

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
    // *************************************************************************** // */

    // *************************************************************************** //

    //NUEVAS FUNCIONES //

    // 1. Crear una función estática que reciba un arreglo de enteros llamado notas
//    y retorne un int con el promedio de las notas (promedio entero redondeado hacia abajo).

    public static int promedioNotas(int[] notas) {
        if (notas == null || notas.length == 0) {
            return 0;
        }

        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }

        // División entera = promedio redondeado hacia abajo automáticamente
        return suma / notas.length;
    }

// 2. Crear una función estática que reciba un arreglo de enteros llamado numeros
//    y un int limite, y retorne cuántos elementos del arreglo son estrictamente mayores que limite.

    public static int contarMayoresQue(int[] numeros, int limite) {
        if (numeros == null || numeros.length == 0) {
            return 0;
        }

        int contador = 0;
        for (int n : numeros) {
            if (n > limite) {
                contador++;
            }
        }
        return contador;
    }

// 3. Crear una función estática que reciba un arreglo de String llamado palabras
//    y un String palabraBuscada, y retorne true si la palabra existe en el arreglo
//    ignorando mayúsculas y minúsculas, de lo contrario retorne false.

    public static boolean buscarPalabra(String[] palabras, String palabraBuscada) {
        if (palabras == null || palabras.length == 0 || palabraBuscada == null) {
            return false;
        }

        for (String p : palabras) {
            if (p != null && p.equalsIgnoreCase(palabraBuscada)) {
                return true;
            }
        }
        return false;
    }

// 4. Crear una función estática que reciba dos String: nombres y apellidos,
//    quite espacios sobrantes y retorne un String con el nombre completo donde
//    cada palabra inicia en mayúscula y el resto en minúscula.

    public static String formatearNombreCompleto(String nombres, String apellidos) {
        String texto = nombres + " " + apellidos;
        texto = texto.trim().replaceAll("\\s+", " ");
        String[] palabras = texto.split(" ");
        StringBuilder resultado = new StringBuilder();
        for (String p : palabras) {
            String palabraCap = p.substring(0,1).toUpperCase() + p.substring(1).toLowerCase();
            resultado.append(palabraCap).append(" ");
        }
        return resultado.toString().trim();
    }

// 5. Crear una función estática sin parámetros que imprima en consola un menú de opciones
//    con al menos tres opciones (por ejemplo: 1. Registrar, 2. Listar, 3. Salir).

    public static void mostrarMenu() {
        String redColor = "\u001B[31m";
        String greenColor = "\u001B[32m";
        String yellowColor = "\u001B[33m";
        String blueColor = "\u001B[34m";
        String purpleColor = "\u001B[35m";
        String whiteColor = "\u001B[37m";
        System.out.println(purpleColor + "\n===== MENÚ PRINCIPAL =====" + whiteColor);
        System.out.println(blueColor + "1." + whiteColor + " Registrar");
        System.out.println(blueColor + "2." + whiteColor + " Listar");
        System.out.println(blueColor + "3." + whiteColor + " Salir\n");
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


}