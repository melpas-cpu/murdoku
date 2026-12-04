import java.util.Scanner;

public class Murdoku {

    static final int TAM = 7;

    // Identificadores de las zonas
    static final int PICNIC = 1;
    static final int JARDIN = 2;
    static final int ESTANQUE = 3;
    static final int CENADOR = 4;

    // Identificadores de los elementos
    static final int VACIO = 0;
    static final int SILLA = 1;
    static final int ALFOMBRA = 2;
    static final int ARBOL = 3;
    static final int FLORES = 4;
    static final int PIEDRA = 5;
    static final int MESA = 6;

    // Colores para la consola
    static final String RESET = "\u001B[0m";

    static final String VERDE = "\u001B[32m";
    static final String AMARILLO = "\u001B[33m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";
    static final String ROJO = "\u001B[31m";
    static final String NEGRITA = "\u001B[1m";
    static final String GRIS = "\u001B[90m";
    static final String ROSA = "\u001B[95m";

    // Colores de fondo
    static final String FONDO_VERDE = "\u001B[42m";
    static final String FONDO_AZUL = "\u001B[44m";
    static final String FONDO_MORADO = "\u001B[45m";

    static Scanner teclado = new Scanner(System.in);

    // Tablero donde se colocan los personajes
    static char[][] tablero = new char[TAM][TAM];

    // Elementos fijos del escenario
    static int[][] elementos = {
        {0, 1, 1, 0, 4, 0, 4},
        {3, 2, 2, 0, 0, 0, 4},
        {0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 5, 0, 0, 3},
        {1, 0, 0, 0, 0, 0, 1},
        {0, 0, 0, 0, 0, 0, 1},
        {2, 2, 1, 0, 1, 6, 0}
    };

    // Zona a la que pertenece cada casilla
    static int[][] zonas = {
        {1, 1, 1, 1, 2, 2, 2},
        {1, 1, 1, 1, 2, 2, 2},
        {1, 1, 3, 3, 2, 2, 2},
        {1, 1, 3, 3, 3, 2, 2},
        {1, 1, 3, 3, 4, 4, 4},
        {1, 1, 1, 3, 4, 4, 4},
        {1, 1, 1, 1, 4, 4, 4}
    };

    // Datos de los personajes
    static String[] nombres = {
        "Avery", "Bruno", "Christian",
        "Daphne", "Ethan", "Fabian", "Vicky"
    };

    static char[] letras = {
        'A', 'B', 'C', 'D', 'E', 'F', 'V'
    };

    // Indica qué personajes ya están colocados
    static boolean[] colocados = new boolean[7];


    public static void main(String[] args) {

      int opcion;
    
      mostrarIntroduccion();
      mostrarInstrucciones();

    do {
        limpiarConsola();

        mostrarTitulo();

        mostrarTablero();

        mostrarPersonajes();

        mostrarMenu();

        if (teclado.hasNextInt()) {
            opcion = teclado.nextInt();
        } else {
            System.out.println("Debes introducir un numero.");
            teclado.next();
            opcion = -1;

        }

        switch (opcion) {

            case 1:
                colocarPersonaje();
                break;

            case 2:
                retirarPersonaje();
                break;

            case 3:
                if (!todosColocados()) {
                    System.out.println(AMARILLO + "Todavia faltan personajes por colocar." + RESET);

                } else if (!comprobarPistas()) {
                    System.out.println(ROJO + "No se cumplen todas las pistas." + RESET);

                } else {

                    int culpable = buscarCulpable();

                    if (culpable == -1) {
                        System.out.println("Vicky debe compartir zona con exactamente un personaje.");
                    } else {
                        System.out.println(VERDE + NEGRITA + "¡CASO RESUELTO!" + RESET);
                        System.out.println(AMARILLO + NEGRITA
                            + "El culpable es: " + nombres[culpable]
                            + RESET);
                    }
                }
                break;

            case 0:
                System.out.println();
                System.out.println(MORADO + NEGRITA
                        + "======================================");
                System.out.println("       ¡GRACIAS POR JUGAR A MURDOKU!");
                System.out.println("======================================"
                        + RESET);
                break;
            
            case -1:
                break;

            default:
                System.out.println("Opcion incorrecta.");

        }

    } while (opcion != 0);

}

    public static void mostrarInstrucciones() {

        System.out.println();

        System.out.println(FONDO_AZUL + NEGRITA
                + "          COMO JUGAR A MURDOKU          "
                + RESET);

        System.out.println();

        System.out.println(NEGRITA + "OBJETIVO DEL JUEGO" + RESET);
        System.out.println("Coloca a los siete personajes en el tablero");
        System.out.println("y descubre quien es el culpable del picnic.");

        System.out.println();

        System.out.println(NEGRITA + "REGLAS BASICAS" + RESET);
        System.out.println("- Cada personaje tiene una pista personal.");
        System.out.println("- No puede haber dos personajes en la misma fila.");
        System.out.println("- No puede haber dos personajes en la misma columna.");
        System.out.println("- Solo se pueden ocupar casillas transitables.");
        System.out.println("- Puedes retirar personajes si necesitas cambiar su posicion.");

        System.out.println();

        System.out.println(NEGRITA + "COMO EMPEZAR" + RESET);
        System.out.println("Utiliza el menu para colocar o retirar personajes.");
        System.out.println("Cuando todos esten colocados, intenta resolver el caso.");

        System.out.println();
    }
    public static void mostrarTitulo() {
        System.out.println();

        System.out.println(FONDO_VERDE + NEGRITA
                + "==============================================");

        System.out.println("           MURDOKU - EL CASO DEL PICNIC       ");

        System.out.println("==============================================" + RESET);

        System.out.println();
    }

    public static void mostrarTablero() {

        System.out.println();

        System.out.println(FONDO_MORADO + NEGRITA
                + " TABLERO DEL PICNIC "
                + RESET);

        System.out.println();

        System.out.println("    1 2 3 4 5 6 7");

        for (int fila = 0; fila < TAM; fila++) {

            System.out.print((fila + 1) + " | ");

            for (int columna = 0; columna < TAM; columna++) {

                if (tablero[fila][columna] != '\0') {

                    System.out.print(tablero[fila][columna] + " ");

                } else if (esTransitable(fila, columna)
                        && hayPersonajeEnFilaOColumna(fila, columna)) {

                    System.out.print("X ");

                } else {

                    char simbolo = simboloElemento(elementos[fila][columna]);

                    switch (elementos[fila][columna]) {

                        case SILLA:
                            System.out.print(AMARILLO + simbolo + RESET + " ");
                            break;

                        case ALFOMBRA:
                            System.out.print(MORADO + simbolo + RESET + " ");
                            break;

                        case ARBOL:
                            System.out.print(VERDE + simbolo + RESET + " ");
                            break;

                        case FLORES:
                            System.out.print(ROSA + simbolo + RESET + " ");
                            break;

                        case PIEDRA:
                            System.out.print(GRIS + simbolo + RESET + " ");
                            break;

                        case MESA:
                            System.out.print(AZUL + simbolo + RESET + " ");
                            break;

                        default:
                            System.out.print(simbolo + " ");
                            break;
                    }
                }
            }

            System.out.println();
        }

        // AQUÍ EMPIEZA LA LEYENDA

        System.out.println();

        System.out.println(NEGRITA + "========== LEYENDA DEL TABLERO ==========" + RESET);

        System.out.println(AMARILLO + "S" + RESET + " = Silla");
        System.out.println(MORADO + "=" + RESET + " = Alfombra");
        System.out.println(VERDE + "T" + RESET + " = Arbol");
        System.out.println(ROSA + "*" + RESET + " = Flores");
        System.out.println(GRIS + "P" + RESET + " = Piedra");
        System.out.println(AZUL + "M" + RESET + " = Mesa");

        System.out.println();

        System.out.println(NEGRITA + "========== OTROS SIMBOLOS ==========" + RESET);

        System.out.println(AMARILLO + "A, B, C, D, E, F, V" + RESET
                + " = Personajes");

        System.out.println(ROJO + "X" + RESET
                + " = Casilla transitable descartada por fila o columna ocupada");

        System.out.println("." + " = Casilla vacia");

        System.out.println();

        System.out.println(NEGRITA + "========== ZONAS DEL PICNIC ==========" + RESET);

        System.out.println(VERDE + "Zona 1" + RESET + " = Picnic");
        System.out.println(VERDE + "Zona 2" + RESET + " = Jardin");
        System.out.println(VERDE + "Zona 3" + RESET + " = Estanque");
        System.out.println(VERDE + "Zona 4" + RESET + " = Cenador");
    }

    // Muestra los personajes que todavía NO se han colocado en el tablero
    public static void mostrarPersonajes(){

        System.out.println();

        System.out.println(AMARILLO + NEGRITA
            + "========== PERSONAJES PENDIENTES =========="
            + RESET);

        for (int i = 0; i < nombres.length; i++) {
        
            if (colocados[i] == false) {

            System.out.println(letras[i] + " - " + nombres[i]);
            }
        }
    }

    public static void mostrarMenu() {

        System.out.println();

        System.out.println(FONDO_AZUL + NEGRITA
            + "============= MENU PRINCIPAL ============="
            + RESET);

        System.out.println(VERDE + "1." + RESET + " Colocar personaje");
        System.out.println(AMARILLO + "2." + RESET + " Retirar personaje");
        System.out.println(MORADO + "3." + RESET + " Intentar resolver el caso");
        System.out.println(ROJO + "0." + RESET + " Salir del juego");
        System.out.print(AZUL + NEGRITA
            + "Elige una opcion: "
            + RESET);

}

    // Permitir colocar un personaje en el tablero
    public static void colocarPersonaje() {

        System.out.print("Introduce la letra del personaje: ");
        char letra = teclado.next().toUpperCase().charAt(0);

        int indice = -1;

        // Buscar el personaje en el array
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == letra) {
                indice = i;
            }
        }

        // Comprobacion que el personaje existe
        if (indice == -1) {
            System.out.println("Personaje no encontrado.");
            return;
        }

        // Comprobacion que no este colocado anteriormente
        if (colocados[indice] == true) {
            System.out.println(ROJO
                + "Ese personaje ya está colocado." + RESET);
            return;
        }

        // Pedir y comprobar la fila
        System.out.print("Introduce la fila (1-7): ");

        if (!teclado.hasNextInt()) {
            System.out.println(ROJO + NEGRITA
                + "Debes introducir un numero."
                + RESET);
            teclado.next();
            return;
        }

        int fila = teclado.nextInt() - 1;

        // Pedir y comprobar la columna
        System.out.print("Introduce la columna (1-7): ");

        if (!teclado.hasNextInt()) {
            System.out.println("Debes introducir un numero.");
            teclado.next();
            return;
        }

        int columna = teclado.nextInt() - 1;

        // Comprobacion de los limites del tablero
        if (fila < 0 || fila >= TAM || columna < 0 || columna >= TAM) {
            System.out.println("Coordenadas incorrectas.");
            return;
        }

        // Comprobacion si la casilla es transitable
        if (esTransitable(fila, columna) == false) {
            System.out.println("Esta casilla no es transitable.");
            return;
        }

        // Comprobacion si la casilla esta ocupada
        if (tablero[fila][columna] != '\0') {
            System.out.print(AMARILLO + NEGRITA
                + tablero[fila][columna]
                + RESET);
            return;
        }

        // Comprobacion de la pista de Avery
        if (letra == 'A' && elementos[fila][columna] != ALFOMBRA) {
            System.out.println("Avery debe estar sobre una alfombra.");
            return;
        }

        // Comprobacion de la pista de Bruno
        if (letra == 'B' &&
            (elementos[fila][columna] != SILLA ||
            zonas[fila][columna] != CENADOR)) {
            System.out.println("Bruno debe estar en una silla del cenador.");
            return;
        }

        // Comprobacion de la pista de Christian
        if (letra == 'C' && zonas[fila][columna] != PICNIC) {
            System.out.println("Christian debe estar en la zona de picnic.");
            return;
        }

        // Comprobacion de la pista de Daphne
        if (letra == 'D' &&
            (!tieneAlrededor(fila, columna, FLORES) ||
            !tieneAlrededor(fila, columna, ARBOL))) {
            System.out.println("Daphne debe estar junto a las flores y a un arbol.");
            return;
        }

        // Comprobacion de la pista de Ethan
        if (letra == 'E' && elementos[fila][columna] != SILLA) {
            System.out.println("Ethan debe estar en una silla.");
            return;
        }

        // Comprobacion de la pista de Fabian
        if (letra == 'F' && zonas[fila][columna] != ESTANQUE) {
            System.out.println("Fabian debe estar en la zona del estanque.");
            return;
        }

        // Buscamos la fila donde esta Ethan
        int filaEthan = -1;

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (tablero[i][j] == 'E') {
                    filaEthan = i;
                }
            }
        }

        // Comprobamos que Fabian este al norte de Ethan
        if (letra == 'F' && filaEthan != -1 && fila >= filaEthan) {
            System.out.println("Fabian debe estar al norte de Ethan.");
            return;
        }

        // Comprobacion de si hay otro personaje en la misma fila
        for (int i = 0; i < TAM; i++) {
            if (tablero[fila][i] != '\0') {
                System.out.println("Ya hay un personaje en esa fila.");
                return;
            }
        }

        // Comprobamos si hay otro personaje en la misma columna
        for (int i = 0; i < TAM; i++) {
            if (tablero[i][columna] != '\0') {
                System.out.println("Ya hay un personaje en esa columna.");
                return;
            }
        }

        // Colocamos el personaje
        tablero[fila][columna] = letra;
        colocados[indice] = true;

        System.out.println(VERDE + NEGRITA
            + "¡PERSONAJE COLOCADO CORRECTAMENTE!"
            + RESET);

        System.out.println(AMARILLO
            + "Personaje: " + nombres[indice]
            + RESET);
    }


    public static void retirarPersonaje() {

        System.out.println("¿Qué personaje quieres retirar?");
        char letra = teclado.next().toUpperCase().charAt(0);

        int indice = -1;

        // Buscamos el personaje
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == letra) {
                indice = i;
            }
        }

        // Comprobamos que exista
        if (indice == -1) {
            System.out.println("Ese personaje no existe.");
            return;
        }

        // Comprobamos que esté colocado
        if (!colocados[indice]) {
            System.out.println(ROJO + "Ese personaje no esta colocado." + RESET);
            return;
        }

        // Buscamos su posición y lo retiramos
        for (int fila = 0; fila < TAM; fila++) {
            for (int columna = 0; columna < TAM; columna++) {
                if (tablero[fila][columna] == letra) {
                    tablero[fila][columna] = '\0';
                }
            }
        }

        colocados[indice] = false;

        System.out.println(VERDE + "Personaje retirado correctamente." + RESET);
}

    // Devuelve el símbolo correspondiente a un elemento
    public static char simboloElemento(int elemento) {

        switch (elemento) {

            case SILLA:
                return 'S';

            case ALFOMBRA:
                return '=';

            case ARBOL:
                return 'T';

            case FLORES:
                return '*';

            case PIEDRA:
                return 'P';

            case MESA:
                return 'M';

            default:
                return '.';

        }

    }

    public static boolean todosColocados() {

        for (int i = 0; i < colocados.length; i++) {
            if (!colocados[i]) {
                return false;
            }
        }

        return true;
    }

    // Comprueba si una casilla puede ser ocupada
    public static boolean esTransitable(int fila, int columna) {

        int elemento = elementos[fila][columna];

        return elemento == VACIO
            || elemento == SILLA
            || elemento == ALFOMBRA;

    }

    public static boolean tieneAlrededor(int fila, int columna, int elemento) {

        // Arriba
        if (fila > 0
                && elementos[fila - 1][columna] == elemento
                && zonas[fila - 1][columna] == zonas[fila][columna]) {
            return true;
        }

        // Abajo
        if (fila < TAM - 1
                && elementos[fila + 1][columna] == elemento
                && zonas[fila + 1][columna] == zonas[fila][columna]) {
            return true;
        }

        // Izquierda
        if (columna > 0
                && elementos[fila][columna - 1] == elemento
                && zonas[fila][columna - 1] == zonas[fila][columna]) {
            return true;
        }

        // Derecha
        if (columna < TAM - 1
                && elementos[fila][columna + 1] == elemento
                && zonas[fila][columna + 1] == zonas[fila][columna]) {
            return true;
        }

        return false;
    }
    public static int buscarCulpable() {

        int filaVicky = -1;
        int columnaVicky = -1;

        // Buscamos a Vicky
        for (int fila = 0; fila < TAM; fila++) {
            for (int columna = 0; columna < TAM; columna++) {
                if (tablero[fila][columna] == 'V') {
                    filaVicky = fila;
                    columnaVicky = columna;
                }
            }
        }

        // Si Vicky no está colocada, no hay culpable
        if (filaVicky == -1) {
            return -1;
        }

        int culpable = -1;
        int contador = 0;

        // Buscamos personajes en la misma zona que Vicky
        for (int fila = 0; fila < TAM; fila++) {
            for (int columna = 0; columna < TAM; columna++) {

                if (tablero[fila][columna] != '\0'
                        && tablero[fila][columna] != 'V'
                        && zonas[fila][columna] == zonas[filaVicky][columnaVicky]) {

                    contador++;

                    for (int i = 0; i < letras.length; i++) {
                        if (letras[i] == tablero[fila][columna]) {
                            culpable = i;
                        }
                    }
                }
            }
        }

        // Debe haber exactamente un personaje en la zona de Vicky
        if (contador == 1) {
            return culpable;
        }

        return -1;
    }

    public static boolean comprobarPistas() {

        for (int fila = 0; fila < TAM; fila++) {
            for (int columna = 0; columna < TAM; columna++) {

                char letra = tablero[fila][columna];

                if (letra == 'A' && elementos[fila][columna] != ALFOMBRA) {
                    return false;
                }

                if (letra == 'B' &&
                    (elementos[fila][columna] != SILLA ||
                    zonas[fila][columna] != CENADOR)) {
                    return false;
                }

                if (letra == 'C' && zonas[fila][columna] != PICNIC) {
                    return false;
                }

                if (letra == 'D' &&
                    (!tieneAlrededor(fila, columna, FLORES) ||
                    !tieneAlrededor(fila, columna, ARBOL))) {
                    return false;
                }

                if (letra == 'E' && elementos[fila][columna] != SILLA) {
                    return false;
                }

                if (letra == 'F') {
                    int filaEthan = -1;

                    for (int i = 0; i < TAM; i++) {
                        for (int j = 0; j < TAM; j++) {
                            if (tablero[i][j] == 'E') {
                                filaEthan = i;
                            }
                        }
                    }

                    if (zonas[fila][columna] != ESTANQUE ||
                        fila >= filaEthan) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public static boolean hayPersonajeEnFilaOColumna(int fila, int columna) {

        for (int i = 0; i < TAM; i++) {

            if (tablero[fila][i] != '\0' ||
                tablero[i][columna] != '\0') {
                return true;
            }
        }

        return false;
    }

    public static void limpiarConsola() {
        System.out.print("\u001B[H\u001B[2J");
        System.out.flush();
    }

    public static void mostrarIntroduccion() {

        System.out.println();

        System.out.println(FONDO_MORADO + NEGRITA
                + "       EL MISTERIO DEL PICNIC       "
                + RESET);

        System.out.println();

        System.out.println("Algo terrible ha ocurrido durante el picnic...");
        System.out.println("Vicky ha sido encontrada sin vida.");
        System.out.println("Entre los invitados se esconde el culpable.");

        System.out.println();

        System.out.println(AMARILLO + NEGRITA
                + "¿SERAS CAPAZ DE DESCUBRIR QUIEN HA SIDO?"
                + RESET);

        System.out.println();
    }

}