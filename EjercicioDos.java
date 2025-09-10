public class EjercicioDos {
    public static void main(String[] args) {
        int[][] matriz = new int[3][5];
        int numero = 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = numero;
                numero += 3;
            }
        }

        System.out.println("Matriz de múltiplos de 3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        int sumaTotal = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                sumaTotal += matriz[i][j];
            }
        }
        System.out.println("Sumatoria total: " + sumaTotal);

        for (int i = 0; i < 3; i++) {
            int sumaFila = 0;
            for (int j = 0; j < 5; j++) {
                sumaFila += matriz[i][j];
            }
            System.out.println("Suma de la fila " + (i+1) + ": " + sumaFila);
        }

        for (int j = 0; j < 5; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < 3; i++) {
                sumaColumna += matriz[i][j];
            }
            System.out.println("Suma de la columna " + (j+1) + ": " + sumaColumna);
        }
    }
}

