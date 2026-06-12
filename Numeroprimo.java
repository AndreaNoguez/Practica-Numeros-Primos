import java.util.Scanner;
public class Numeroprimo{
    public static void main(String[] args) {
        int i = 2;
        int numero =2;
        Scanner entrada = new Scanner(System.in);
        System.out.println("""
                \n\tEsta practica imprime los numeros primos que existen
                \tdel 1 al 100, mediante el uso del ciclo While
                """);
        /*System.out.print("2 3 5 7 ");
        while (i <= 200){
            if((i % 2 != 0) && (i % 3 != 0) && (i % 5 != 0) && (i % 7 != 0)){
                System.out.print(i + " " );
            }
            i++;
        }*/
       while (numero <= 200) {
            int divisor = 2;
            boolean esPrimo = true;

            while (divisor < numero) {
                if (numero % divisor == 0) {
                    esPrimo = false;
                    break;
                }
                divisor++;
            }

            if (esPrimo) {
                System.out.println(numero + " ");
            }

            numero++;
        }
    }
}