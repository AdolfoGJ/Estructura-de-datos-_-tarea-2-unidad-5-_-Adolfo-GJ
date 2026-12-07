package Metodos_de_ordenamiento;

/**
 * Implementacion del algoritmo ShellSort.
 * Ordena un arreglo de enteros de forma ascendente.
 */
public class ShellSort {

    public static void ordenar(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int n = arr.length;

        // El intervalo comienza en n/2 y se reduce a la mitad.
        for (int intervalo = n / 2; intervalo > 0; intervalo /= 2) {

            // Insercion de elementos separados por el intervalo actual.
            for (int i = intervalo; i < n; i++) {
                int temp = arr[i];
                int j = i;

                // Desplaza elementos mayores una posicion de intervalo.
                while (j >= intervalo && arr[j - intervalo] > temp) {
                    arr[j] = arr[j - intervalo];
                    j -= intervalo;
                }

                // Coloca el valor temporal en su posicion.
                arr[j] = temp;
            }
        }
    }

    public static void imprimirArreglo(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}
