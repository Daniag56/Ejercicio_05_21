import java.util.Scanner;

public class Ejercicio21 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int num ,sumaImpares = 0, contadorImpares = 0, maximo = 0,i = 0;
            boolean hayNumeros = false;
            
            System.out.println("Introduce números positivos. Para terminar, introduce un número negativo.");
            
            do {
                num = sc.nextInt();
                
                if (num >= 0) {
                    i++;
                    if (!hayNumeros) {
                        maximo = num;
                        hayNumeros = true;
                    }
                    
                    if (num > maximo) {
                        maximo = num;
                    }
                    
                    if (num % 2 != 0) {
                        sumaImpares = sumaImpares + num;
                        contadorImpares = contadorImpares + 1;
                    }
                }
                
            } while (num >= 0);
            
            System.out.println("Se han introducido: "+i);
            if (contadorImpares > 0) {
                double media = (double) sumaImpares / contadorImpares;
                System.out.println("Media de los impares: " + media);
            }
            
            if (hayNumeros) {
                System.out.println("El número mayor introducido fue: " + maximo);
            } else {
                System.out.println("No se introdujeron números válidos.");
            }
        }
    }
}
