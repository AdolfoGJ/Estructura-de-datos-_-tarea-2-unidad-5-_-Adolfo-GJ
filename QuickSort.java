package Metodos_de_ordenamiento;

/**
 * Implementacion del algoritmo QuickSort.
 * Ordena un arreglo de enteros de forma ascendente.
 */
public class QuickSort {

    public static void ordenar(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        ordenar(arr, 0, arr.length - 1);
    }

    private static void ordenar(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = particionar(arr, inicio, fin);
            ordenar(arr, inicio, indicePivote - 1);
            ordenar(arr, indicePivote + 1, fin);
        }
    }

    private static int particionar(int[] arr, int inicio, int fin) {
        int pivote = arr[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arr[j] <= pivote) {
                i++;
                intercambiar(arr, i, j);
            }
        }

        intercambiar(arr, i + 1, fin);
        return i + 1;
    }

    private static void intercambiar(int[] arr, int i, int j) {
        int temporal = arr[i];
        arr[i] = arr[j];
        arr[j] = temporal;
    }

    public static void imprimirArreglo(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}
