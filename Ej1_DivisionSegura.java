import java.util.Scanner;
public class Ej1_DivisionSegura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese dividendo: "); int a = sc.nextInt();
            System.out.print("Ingrese divisor: "); int b = sc.nextInt();
            System.out.println("Resultado: " + (a / b));
        } catch (ArithmeticException e) { System.out.println("No se puede dividir por cero."); }
    }
}
