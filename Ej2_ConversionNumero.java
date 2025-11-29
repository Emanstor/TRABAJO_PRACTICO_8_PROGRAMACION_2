import java.util.Scanner;
public class Ej2_ConversionNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese un número: "); String t = sc.nextLine();
            int n = Integer.parseInt(t); System.out.println("Número: " + n);
        } catch (NumberFormatException e) { System.out.println("Texto inválido."); }
    }
}
