package Metodos_de_ordenamiento;

import java.util.Arrays;

public class PruebaOrdenamiento {

    public static void main(String[] args) {
        int[] datos = {34, 8, 64, 51, 32, 21, 5, 13, 8};

        int[] datosQuick = Arrays.copyOf(datos, datos.length);
        int[] datosShell = Arrays.copyOf(datos, datos.length);

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(datos));

        System.out.println("\nResultado con QuickSort:");
        QuickSort.ordenar(datosQuick);
        QuickSort.imprimirArreglo(datosQuick);

        System.out.println("\nResultado con ShellSort:");
        ShellSort.ordenar(datosShell);
        ShellSort.imprimirArreglo(datosShell);
    }
}
