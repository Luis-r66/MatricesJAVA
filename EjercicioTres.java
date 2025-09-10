public class EjercicioTres {
    public static void main(String[] args) {
        double[][] notas = {
                {3.5, 4.0, 2.8, 5.0, 4.2},
                {3.0, 2.5, 4.8, 3.9, 4.5}
        };

        System.out.println("Notas de los estudiantes:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();
        }

        double suma = 0;
        int cantidad = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 5; j++) {
                suma += notas[i][j];
                cantidad++;
            }
        }
        double promedio = suma / cantidad;
        System.out.println("Promedio de notas: " + promedio);
        
        double mayor = notas[0][0];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 5; j++) {
                if (notas[i][j] > mayor) {
                    mayor = notas[i][j];
                }
            }
        }
        System.out.println("La nota mayor es: " + mayor);
    }
}

