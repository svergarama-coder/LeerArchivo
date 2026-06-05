package lecturaarchivo;

import java.io.FileInputStream;
import java.io.IOException;

public class LeerArchivo {

    public static void main(String[] args) {

        try {
            FileInputStream archivo = new FileInputStream("src/lecturaarchivo/prueba.txt");

            int dato;

            while ((dato = archivo.read()) != -1) {
                System.out.print((char) dato);
            }

            archivo.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}