/*package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // DATOS DE ENTRADA DEL USUARI@

        System.out.print("Ingrese un número: ");
        int numero = leer.nextInt();
        leer.nextLine(); // limpiamos el buffer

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

        // Matriz- esta no se llama por que no es una función sino mas bien un dato
        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // Estos dson datos de prueba para las funciones2

        int[] numeros = {5, 10, 3, 8};
        int[] digitos = {8, 3, 5, 1, 4};


        // LLAMADO A FUNCIONES

        int factorial = calcularFactorial(numero);
        boolean primo = esPrimo(numero);
        String textoInvertido = invertirTexto(texto);
        int segundoMayor = obtenerSegundoMayor(numeros);
        boolean contrasenaValida = validarContrasena(contrasena);
        String nombreCompleto = formatearNombreCompleto(nombres, apellidos);
        int cantidadPalabras = contarPalabras(frase);
        boolean esPalindromoTexto = esPalindromo(textoPalindromo);

        ordenarBurbuja(digitos); // esta es una función void
        // la cual consiste en no devolver ningun valor, solo ejecuta y no entrega resultado
        // por lo tanto solo la llamo y luego la imprimimos.

        // SALIDAS
        System.out.println("\n------ RESULTADOS ------");
        System.out.println("Factorial: " + factorial);
        System.out.println("¿Es primo?: " + primo);

        System.out.println("Matriz:");
        imprimirMatriz(matriz);

        System.out.println("Texto invertido: " + textoInvertido);
        System.out.println("Segundo mayor del arreglo: " + segundoMayor);
        System.out.println("¿La contraseña es válida?: " + contrasenaValida);
        System.out.println("Nombre completo: " + nombreCompleto);
        System.out.println("Cantidad de palabras: " + cantidadPalabras);
        System.out.println("¿Es palíndromo?: " + esPalindromoTexto);

        System.out.print("Arreglo ordenado: ");
        for (int num : digitos) {
            System.out.print(num + " ");
        }
    }


    //FABRICA DE FUNCIONES

    //1. calcular factorial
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
    }*/

package org.example;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hola Mundo!");
        Scanner leer = new Scanner(System.in);

        // Simulando pedir Datos
        System.out.print("Ingrese un número: ");
        int numero = leer.nextInt();

        System.out.print("Ingrese la longitud esperada: ");
        int longitudEsperada = leer.nextInt();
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

        System.out.print("Ingrese un texto con caracteres numéricos: ");
        String textoUno = leer.nextLine();

        System.out.print("Ingrese la cédula: ");
        String cedula = leer.nextLine();


        // ARREGLOS
        int[][] matriz = {{1, 2, 3}, {4, 5, 6}};
        int[] numeros = {5, 10, 3, 8};
        int[] digitos = {8, 3, 5, 1, 4};
        int[] notas = {5, 4, 3, 5};
        int[] listaNumeros = {2, 5, 8, 1, 10};
        int limite = 4;
        String[] palabras = {"Hola", "Mundo", "Comer", "Dormir"};
        String palabraBuscada = "comer";

        int[] valores = {2, 5, 8, 12, 15};
        int objetivo = 10;


        // LLAMANDO FUNCIONES
        int factorial = calcularFactorial(numero);
        boolean palindromo = esPalindromo(textoPalindromo);
        ordenarBurbuja(digitos);

        int promedio = promedioEntero(notas);
        int resultado = contarMayoresQueLimite(listaNumeros, limite);
        boolean existe = existePalabra(palabras, palabraBuscada);
        String obtenerNombreCompleto = normalizarNombre(nombresEntrada, apellidosEntrada);
        mostrarMenu();

        int cantidadDigitos = contarDigitos(textoUno);
        boolean esValida = validarCedula(cedula, longitudEsperada);

        int solucion = numeroMasCercano(valores, objetivo);
        String mensaje = saludarSegunHora(10, "Juan");

        // SALIDAS
        System.out.println("Factorial: " + factorial);
        System.out.println("El texto es palíndromo? " + palindromo);

        System.out.print("Arreglo ordenado: ");
        for (int i = 0; i < digitos.length; i++) {
            System.out.print(digitos[i] + " ");
        }
        System.out.println();

        System.out.println("Promedio entero: " + promedio);
        System.out.println("Cantidad de mayores que " + limite + ": " + resultado);
        System.out.println("¿Existe la palabra?: " + existe);
        System.out.println("Nombre completo: " + obtenerNombreCompleto);
        System.out.println("Cantidad de caracteres numéricos: " + cantidadDigitos);
        System.out.println("¿La cédula es válida?: " + esValida);
        System.out.println("Número más cercano al objetivo: " + solucion);
        System.out.println(mensaje);

    }
    // FABRICA DE FUNCIONES
    // calcular factorial
    public static int calcularFactorial(int numero) {
        if (numero < 0) return -1;
        int resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // esPalindromo
    public static boolean esPalindromo(String texto) {
        if (texto == null) return false;
        texto = texto.toLowerCase().replace(" ", "");
        int i = 0, j = texto.length() - 1;
        while (i < j) {
            if (texto.charAt(i) != texto.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    // ordenar burbija
    public static void ordenarBurbuja(int[] numeros) {
        if (numeros == null || numeros.length == 0) return;

        boolean huboIntercambio = true;
        int limite = numeros.length - 1;

        while (huboIntercambio) {
            huboIntercambio = false;
            for (int i = 0; i < limite; i++) {
                if (numeros[i] > numeros[i + 1]) {
                    int temp = numeros[i];
                    numeros[i] = numeros[i + 1];
                    numeros[i + 1] = temp;
                    huboIntercambio = true;
                }
            }
            limite--;
        }
    }

// 1. Crear una función estática que reciba un arreglo de enteros llamado notas y retorne un int con el promedio de las notas
// (promedio entero redondeado hacia abajo).

    public static int promedioEntero(int[] notas) {
        if (notas == null || notas.length == 0) return 0;
        int suma = 0;
        for (int nota : notas) suma += nota;
        return suma / notas.length;
    }

//2. Crear una función estática que reciba un arreglo de enteros llamado numeros y un int limite, y retorne cuántos elementos
//del arreglo son estrictamente mayores que limite.

    public static int contarMayoresQueLimite(int[] listaNumeros, int limite) {
        if (listaNumeros == null || listaNumeros.length == 0) return 0;

        int contador = 0;
        for (int num : listaNumeros) {
            if (num > limite) contador++;
        }
        return contador;
    }

//3. Crear una función estática que reciba un arreglo de String llamado palabras y un String palabraBuscada, y retorne true
// si la palabra existe en el arreglo ignorando mayúsculas y minúsculas, de lo contrario retorne false.

    public static boolean existePalabra(String[] palabras, String palabraBuscada) {
        if (palabras == null || palabraBuscada == null) return false;

        for (String palabra : palabras) {
            if (palabra.equalsIgnoreCase(palabraBuscada)) return true;
        }
        return false;
    }
//4.Crear una función estática que reciba dos String: nombres y apellidos, quite espacios sobrantes y retorne un String con el nombre completo donde
//cada palabra inicia en mayúscula y el resto en minúscula.

    public static String normalizarNombre(String nombres, String apellidos) {
        if (nombres == null) nombres = "";
        if (apellidos == null) apellidos = "";

        String texto = (nombres + " " + apellidos).trim();
        String[] partes = texto.split("\\s+");

        String resultado = "";
        for (String p : partes) {
            resultado += p.substring(0, 1).toUpperCase() +
                    p.substring(1).toLowerCase() + " ";
        }
        return resultado.trim();
    }

//5.Crear una función estática sin parámetros que imprima en consola un menú de opciones con al menos tres opciones (por ejemplo: 1. Registrar, 2. Listar, 3. Salir).

    public static void mostrarMenu() {
        System.out.println("= MENÚ DE OPCIONES =");
        System.out.println("1. Registrar");
        System.out.println("2. Listar");
        System.out.println("3. Salir");
        System.out.println("===================");
    }

    //6. Crear una función estática que reciba un String llamado texto y retorne un int con la cantidad de caracteres numéricos (0–9) que aparecen en ese texto.
    public static int contarDigitos(String textoUno) {
        if (textoUno == null) return 0;

        int contador = 0;
        for (int i = 0; i < textoUno.length(); i++) {
            if (Character.isDigit(textoUno.charAt(i))) contador++;
        }
        return contador;
    }

//7. Crear una función estática que reciba un String llamado cedula y un int longitudEsperada, y retorne true si la cédula tiene exactamente esa longitud
//y todos sus caracteres son dígitos, de lo contrario retorne false.

    public static boolean validarCedula(String cedula, int longitudEsperada) {
        if (cedula == null) return false;
        if (cedula.length() != longitudEsperada) return false;

        for (char c : cedula.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
//8. Crear una función estática que reciba un arreglo de enteros llamado numeros y un int objetivo, y retorne el número del arreglo
// cuya diferencia absoluta con objetivo sea la más pequeña. Si el arreglo está vacío, retornar Integer.MIN_VALUE.

    public static int numeroMasCercano(int[] valores, int objetivo) {
        if (valores == null || valores.length == 0) return Integer.MIN_VALUE;

        int masCercano = valores[0];
        int minDif = Math.abs(valores[0] - objetivo);

        for (int v : valores) {
            int dif = Math.abs(v - objetivo);
            if (dif < minDif) {
                minDif = dif;
                masCercano = v;
            }
        }
        return masCercano;
    }

//9. Crear una función estática que reciba un int hora (entre 0 y 23) y un String nombre, y retorne un saludo dependiendo de la hora:
//0–11: "Buenos días", 12–17: "Buenas tardes", 18–23: "Buenas noches",seguido del nombre (por ejemplo: "Buenos días Juan").

    public static String saludarSegunHora(int hora, String nombre) {
        if (nombre == null) nombre = "";

        String saludo;
        if (hora >= 0 && hora <= 11) saludo = "Good morning";
        else if (hora <= 17) saludo = "Good evening";
        else if (hora <= 23) saludo = "Good night";
        else saludo = "Hora no válida";

        return saludo + " " + nombre;
    }
//10. Crear una función estática que reciba dos String: texto1 y texto2,y retorne true si son anagramas entre sí (tienen las mismas letras
//  con la misma cantidad), ignorando espacios y mayúsculas/minúsculas; de lo contrario retorne false.

}