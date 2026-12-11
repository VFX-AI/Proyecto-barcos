import java.util.Random;
import java.util.Scanner;

public class Ejemplo17_array {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        String[][] matriz = { {" ", "A", "B", "C", "D"}, {"1", "*", "*", "*", "*"}, {"2", "*", "*", "*", "*"}, {"3", "*", "*", "*", "*"}, {"4", "*", "*", "*", "*"} };

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        int filaObjetivo = random.nextInt(1, 5);
        int columnaObjetivo = random.nextInt(1, 5);
        matriz[filaObjetivo][columnaObjetivo] = "X";

        boolean encontrado = false;
        while (!encontrado) {
            System.out.print("Introduce una coordenada (por ejemplo, B1): ");
            String coordenada = entrada.nextLine();

            int columna = coordenada.charAt(0) - 'A' + 1;
            int fila = coordenada.charAt(1) - '0';

            if (matriz[fila][columna].equals("X")) {
                System.out.println("¡Tocado! Encontraste el objetivo.");
                encontrado = true;
            } else if (matriz[fila][columna].equals("O")) {
                System.out.println("Ya probaste esa coordenada.");
                continue;
            } else {
                System.out.println("Agua.");
                matriz[fila][columna] = "O";
            }

        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        entrada.close();

        System.out.println("Juego Completado");
    }
}
