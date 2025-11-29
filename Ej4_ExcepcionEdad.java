import java.util.Scanner;
public class Ej4_ExcepcionEdad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Edad: "); int edad = sc.nextInt();
            if (edad < 0 || edad > 120) throw new EdadInvalidaException("Edad fuera de rango");
            System.out.println("Edad válida.");
        } catch (EdadInvalidaException e) { System.out.println("Error: " + e.getMessage()); }
    }
}
