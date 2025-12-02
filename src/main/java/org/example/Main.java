package org.example;



public class Main {
    public static void main(String[] args) {

        //NECESITO LLAMAR LAS FUNCIONES QUE YA ESTABAN

        // 1. Calcular factorial
        System.out.println("Factorial de 5: " + calcularFactorial(5));

        // 2. Saber si un número es primo
        System.out.println("¿7 es primo? " + esPrimo(7));

        // 3. Imprimir una matriz
        int[][] matrizEjemplo = {
                {1, 2, 3},
                {4, 5, 6}
        };
        System.out.println("Matriz:");
        imprimirMatriz(matrizEjemplo);

        // 4. Invertir un texto
        System.out.println("Invertido: " + invertirTexto("Hola mundo"));

        // 5. Obtener segundo mayor
        int[] numeros1 = {9, 4, 6, 8};
        System.out.println("Segundo mayor: " + obtenerSegundoMayor(numeros1));

        // 6. Validar contraseña
        System.out.println("¿Contraseña válida?: " + validarContrasena("Hola1234"));

        // 7. Formatear nombre completo a mayúsculas
        System.out.println(formatearNombreCompleto(" fannerys ", " guardia cuesta "));

        // 8. Contar palabras
        System.out.println("Cantidad de palabras: " + contarPalabras("Hola mundo en Java"));

        // 9. Ver si es palíndromo
        System.out.println("¿Es palíndromo?: " + esPalindromo("Anita lava la tina"));

        // 10. Ordenar arreglo por burbuja
        int[] numeros2 = {5, 3, 8, 1};
        ordenarBurbuja(numeros2);
        System.out.print("Arreglo ordenado: ");
        for (int n : numeros2) {
            System.out.print(n + " ");
        }
        System.out.println();


        // ================================
        // LLAMANDO LAS 10 NUEVAS FUNCIONES DEL TALLER
        // ================================

        System.out.println("\n=== FUNCIONES DEL TALLER ===");

        // 1. Promedio de notas
        int[] notas = {5, 4, 3};
        System.out.println("Promedio: " + calcularPromedio(notas));

        // 2. Contar mayores que un límite
        System.out.println("Mayores que 4: " + contarMayoresQue(numeros1, 4));

        // 3. Buscar palabra sin importar mayúsculas
        String[] palabras = {"Hola", "Mundo", "Java"};
        System.out.println("¿Existe 'java'?: " + buscarPalabra(palabras, "java"));

        // 4. Formatear nombres bonitos
        System.out.println(formatearNombreBonito("fannerys alejandra", "guardia cuesta"));

        // 5. Mostrar menú
        mostrarMenu();

        // 6. Contar dígitos en un texto
        System.out.println("Dígitos en 'Año 2025': " + contarDigitos("Año 2025"));

        // 7. Validar cédula
        System.out.println("¿Cédula válida?: " + validarCedula("1234567890", 10));

        // 8. Número más cercano
        int[] lista = {2, 10, 15, 20};
        System.out.println("Número más cercano a 12: " + numeroMasCercano(lista, 12));

        // 9. Saludo según hora
        System.out.println(saludarSegunHora(15, "Fannerys"));

        // 10. Son anagramas
        System.out.println("¿Roma y amor son anagramas?: " + sonAnagramas("Roma", "Amor"));
    }


    // FUNCIONES ORIGINALES DEL PROFE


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
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido = invertido + texto.charAt(i);
        }
        return invertido;
    }

    public static int obtenerSegundoMayor(int[] numeros) {
        if (numeros == null || numeros.length < 2) {
            return Integer.MIN_VALUE;
        }
        int mayor = Integer.MIN_VALUE;
        int segundo = Integer.MIN_VALUE;

        for (int valor : numeros) {
            if (valor > mayor) {
                segundo = mayor;
                mayor = valor;
            } else if (valor > segundo && valor != mayor) {
                segundo = valor;
            }
        }
        return segundo;
    }

    public static boolean validarContrasena(String contrasena) {
        if (contrasena == null) return false;
        if (contrasena.length() < 8) return false;

        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneNum = false;

        for (char c : contrasena.toCharArray()) {
            if (Character.isUpperCase(c)) tieneMayus = true;
            else if (Character.isLowerCase(c)) tieneMinus = true;
            else if (Character.isDigit(c)) tieneNum = true;
        }

        return tieneMayus && tieneMinus && tieneNum;
    }

    public static String formatearNombreCompleto(String nombres, String apellidos) {
        if (nombres == null) nombres = "";
        if (apellidos == null) apellidos = "";

        String limpio1 = nombres.trim();
        String limpio2 = apellidos.trim();

        return (limpio1 + " " + limpio2).toUpperCase();
    }

    public static int contarPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) return 0;
        String[] partes = texto.trim().split("\\s+");
        return partes.length;
    }

    public static boolean esPalindromo(String texto) {
        if (texto == null) return false;

        String limpio = texto.toLowerCase().replace(" ", "");
        int i = 0, j = limpio.length() - 1;

        while (i < j) {
            if (limpio.charAt(i) != limpio.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public static void ordenarBurbuja(int[] nums) {
        if (nums == null || nums.length == 0) return;

        boolean cambio = true;
        int limite = nums.length - 1;

        while (cambio) {
            cambio = false;
            for (int i = 0; i < limite; i++) {
                if (nums[i] > nums[i + 1]) {
                    int temp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = temp;
                    cambio = true;
                }
            }
            limite--;
        }
    }



    // FUNCIONES DEL TALLER


    //1. Promedio de notas
    public static int calcularPromedio(int[] notas) {
        int suma = 0;
        for (int n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }

    //2. Contar mayores que un límite
    public static int contarMayoresQue(int[] numeros, int limite) {
        int contador = 0;
        for (int n : numeros) {
            if (n > limite) contador++;
        }
        return contador;
    }

    //3. Buscar palabra ignorando mayúsculas
    public static boolean buscarPalabra(String[] palabras, String buscada) {
        for (String p : palabras) {
            if (p.equalsIgnoreCase(buscada)) {
                return true;
            }
        }
        return false;
    }

    //4. Formatear nombres bonitos (capitalizados)
    public static String formatearNombreBonito(String nombres, String apellidos) {
        String texto = (nombres + " " + apellidos).trim();
        String[] partes = texto.split("\\s+");

        String resultado = "";
        for (String palabra : partes) {
            String primera = palabra.substring(0, 1).toUpperCase();
            String resto = palabra.substring(1).toLowerCase();
            resultado += primera + resto + " ";
        }
        return resultado.trim();
    }

    //5. Mostrar menú
    public static void mostrarMenu() {
        System.out.println("\n*** MENÚ PRINCIPAL ***");
        System.out.println("1. Registrar");
        System.out.println("2. Listar");
        System.out.println("3. Salir");
    }

    //6. Contar dígitos
    public static int contarDigitos(String texto) {
        int contador = 0;
        for (char c : texto.toCharArray()) {
            if (Character.isDigit(c)) contador++;
        }
        return contador;
    }

    //  7. Validar cédula
    public static boolean validarCedula(String cedula, int longitudEsperada) {
        if (cedula.length() != longitudEsperada) return false;

        for (char c : cedula.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    //8. Número más cercano
    public static int numeroMasCercano(int[] numeros, int objetivo) {
        if (numeros.length == 0) return Integer.MIN_VALUE;

        int masCercano = numeros[0];
        for (int n : numeros) {
            if (Math.abs(n - objetivo) < Math.abs(masCercano - objetivo)) {
                masCercano = n;
            }
        }
        return masCercano;
    }

    //9. Saludo según hora
    public static String saludarSegunHora(int hora, String nombre) {
        if (hora >= 0 && hora <= 11) return "Buenos días " + nombre;
        if (hora <= 17) return "Buenas tardes " + nombre;
        return "Buenas noches " + nombre;
    }

    //10. Anagramas
    public static boolean sonAnagramas(String t1, String t2) {
        t1 = t1.toLowerCase().replace(" ", "");
        t2 = t2.toLowerCase().replace(" ", "");

        if (t1.length() != t2.length()) return false;

        int[] conteo = new int[256];

        for (char c : t1.toCharArray()) conteo[c]++;
        for (char c : t2.toCharArray()) conteo[c]--;

        for (int n : conteo) {
            if (n != 0) return false;
        }
        return true;
    }
}
