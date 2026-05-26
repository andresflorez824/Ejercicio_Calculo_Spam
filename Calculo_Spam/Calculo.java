import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Calculo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the file name: ");
        String nombreArchivo = sc.nextLine();
        sc.close();

        double suma = 0;
        int contador = 0;

        String ultimoRemitente = "";

        try (
                BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
                FileWriter fw = new FileWriter("spam_remitente.txt")
        ) {

            String linea;
            while ((linea = br.readLine()) != null) {

                if (linea.startsWith("From: ")) {
                    ultimoRemitente = linea.substring(6).trim();
                }

                if (linea.startsWith("X-DSPAM-Confidence:")) {

                    String valorTexto = linea.substring(linea.indexOf(":") + 1).trim();
                    double valor = Double.parseDouble(valorTexto);

                    suma += valor;
                    contador++;

                    if (valor > 0.7) {
                        fw.write(ultimoRemitente + " (confidence: " + valor + ")\n");
                    }
                }
            }

            if (contador > 0) {
                double promedio = suma / contador;
                System.out.println("Average spam confidence: " + promedio);
            } else {
                System.out.println("No se encontraron lineas X-DSPAM-Confidence en el archivo.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer o escribir el archivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir un valor numerico: " + e.getMessage());
        }
    }
}