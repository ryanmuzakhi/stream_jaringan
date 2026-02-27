
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class NewInputStream {

    public static void main(String[] args) {
        try (InputStream ia = new FileInputStream("D:/Coolyah/Kelas 2B Sem 4/Pemrograman Jaringan/praktek1.txt")) {
            int data = ia.read();
            while (data != -1) {
                System.out.println((char) data);
                data = ia.read();
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}