import java.io.*;
public class Ej5_TryWithResources {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("archivo2.txt"))) {
            String l; while ((l = br.readLine()) != null) System.out.println(l);
        } catch (IOException e) { System.out.println("Error al leer archivo.");}
    }
}
