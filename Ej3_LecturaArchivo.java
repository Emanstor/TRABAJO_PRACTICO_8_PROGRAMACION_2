import java.io.*;
public class Ej3_LecturaArchivo {
    public static void main(String[] args) {
        try {
            BufferedReader r = new BufferedReader(new FileReader("archivo.txt"));
            String l; while ((l = r.readLine()) != null) System.out.println(l);
            r.close();
        } catch (FileNotFoundException e) { System.out.println("Archivo no encontrado."); }
          catch (IOException e) { System.out.println("Error leyendo archivo."); }
    }
}
