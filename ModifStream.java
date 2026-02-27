
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Scanner;

public class ModifStream {

    public static void main(String[] args) {
        try (OutputStream os = new FileOutputStream("D:/Coolyah/Kelas 2B Sem 4/Pemrograman Jaringan/praktek2.txt", true); Scanner s = new Scanner(System.in)) {
            System.out.println("Masukkan kalimat =");
            String data = s.nextLine();
            os.write(("\n" + data).getBytes());
            os.flush();
            System.out.println("Pengiriman Data Berhasil");
        } catch (IOException e) {
            System.err.println("Pengiriman Data Tidak Berhasil");
        }
    }
}