//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int [][] matriz = {
                {4, 7, -5, 4},
                {0, 3, -2, 6},
                {1, 2, 4, 1},
                {6, 1, 0, 3}
        };
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {              // recorre filas
            for (int j = 0; j < matriz.length; j++) {       // recorre columnas (CORREGIDO)
                if (i != j) {                                  // fuera de la diagonal
                    suma += matriz[i][j];
                }
            }
        }
        System.out.println("La suma es " + suma);
    }
}
