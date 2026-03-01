import java.util.Scanner;

public class metodos {

    public datos[][] llenarMatriz(datos[][] m) {
        Scanner sc = new Scanner(System.in);

            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    datos o = new datos();
                    System.out.println("Ingrese el nombre del producto: ");
                    o.setNombre(sc.next());
                    System.out.println("Ingrese el precio del producto: ");
                    o.setPrecio(sc.nextDouble());
                    System.out.println("Ingrese el stock del producto: ");
                    o.setStock(sc.nextInt());
                    m[i][j] = o;
                }
            }
        return m;
    }

    public void fusionar(datos[][] m1, datos[][] m2) {

        int t = (m1.length * m1[0].length) + (m2.length * m2[0].length);

        datos[][] resultado = new datos[1][t];

        int p = 0;

            for (int i = 0; i < m1.length; i++) {
                for (int j = 0; j < m1[i].length; j++) {
                    resultado[0][p] = m1[i][j];
                    p = p + 1;
                }
            }

        for (int i = 0; i < m2.length; i++) {
            for (int j = 0; j < m2[i].length; j++) {
                int encontrado = -1;
                for (int k = 0; k < p; k++) {
                    if (resultado[0][k].getNombre().equalsIgnoreCase(m2[i][j].getNombre())) {
                        encontrado = k;
                    }
                }
                if (encontrado != -1) {
                    resultado[0][encontrado].setStock(resultado[0][encontrado].getStock() + m2[i][j].getStock());
                } else {
                    resultado[0][p] = m2[i][j];
                    p = p + 1;
                }
            }
        }

        imprimirMatriz(resultado, p);
    }

    public void imprimirMatriz(datos[][] m, int p) {
        System.out.println("Matriz resultante:");
        for (int j = 0; j < p; j++) {
            System.out.println("Nombre: " + m[0][j].getNombre() + " Precio: " + m[0][j].getPrecio() + " Stock: " + m[0][j].getStock());
        }
        System.out.println("-----------------------------");
    }
}