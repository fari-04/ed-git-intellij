/**
 * Este programa sirve para ordenar numeros enteros de
 *  menor a mayor utilizando el metodo de Bubble Sort
 *
 * @author  Felipe Ramirez
 * @version 1.0
 *
 */
public class BubbleSort {

    /* Algoritmo Bubble Sort programado por un desarrollador/a junior que no
	* tuvo cuidado ni tampoco hizo ningún tipo de testeo
	*/

    /**
     * Ordena los numeros enteros del array de menor a mayor.
     * @param a array de numeros que vamos a ordenar.
     */
    public static void bubbleSort(int[] a) {
        int n = a.length-1;
        int num_iter = 0;             // BUG 1
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < (n - i +1); j++) {  //BUG 2
                num_iter++;
                if (a[j - 1] > a[j]) {
                    swap(a, j - 1, j);
                    print(a);
                }
            }
        }
        System.out.println("Num iterations: " + num_iter);
    }

    /**
     * Cambia los valores de posiciondes del array
     * @param a array en donde se realizara el intercambio de posiciones.
     * @param pos1 primera posicion.
     * @param pos2 segunda posicion
     */
    private static void swap(int a[], int pos1, int pos2) {
        int tmp = a[pos1];
        a[pos1] = a[pos2];   // BU4 3
        a[pos2] = tmp;       // BUG 4
    }

    /**
     * Muestra por pantalla los numeros del array.
     * @param a array que se va a mostrar.
     */
    private static void print(int a[]) {
        for (int i = 0; i < a.length; i++) {  // BUG 5
            System.out.print(a[i] + " ");     // BUG 6
        }
        System.out.println();
    }

    /**
     * Metodo principal que ejecuta el programa y prueba el array.
     * @param args argumento de la linea de comando
     */
    public static void main(String args[]) {

        int array[] = {7, 5, 1, 2, 3, 6, 4};
        System.out.print("Unsorted Array: ");
        print(array);

        bubbleSort(array);
        System.out.print("Final Output Bubble Sort: ");
        print(array);

        
        array = new int[]{17, 5, 7, 11, 13, 2, 3, 1, 19};
        System.out.print("Unsorted Array: ");
        print(array);
        
        bubbleSort(array);
        System.out.print("Final Output Bubble Sort: ");
        print(array);
    }
}