package Backend;

import java.sql.Connection;

public class TestKoneksi {

    public static void main(String[] args) {

        try {
            Connection koneksi = DBHelper.getConnection();

            System.out.println("Koneksi database berhasil!");

            koneksi.close();

        } catch (Exception e) {
            System.out.println("Koneksi database gagal!");
            e.printStackTrace();
        }
    }
}
