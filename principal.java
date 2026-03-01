import java.util.Scanner;

public class principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos o = new metodos();

        System.out.println("--- Tienda 1 ---");

        System.out.println("Ingrese las filas de la matriz: ");
        int filas1 = sc.nextInt();

        System.out.println("Ingrese las columnas de la matriz: ");
        int columnas1 = sc.nextInt();


        datos[][] m1 = new datos[filas1][columnas1];
        m1 = o.llenarMatriz(m1);


        System.out.println("--- Tienda 2 ---");

        System.out.println("Ingrese las filas de la matriz: ");
        int filas2 = sc.nextInt();
        
        System.out.println("Ingrese las columnas de la matriz: ");
        int columnas2 = sc.nextInt();

        datos[][] m2 = new datos[filas2][columnas2];
        m2 = o.llenarMatriz(m2);

        o.fusionar(m1, m2);
    }
}
