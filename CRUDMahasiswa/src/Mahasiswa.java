public class Mahasiswa {

    String nim;
    String nama;
    String jurusan;
    int umur;
    String alamat;

    public Mahasiswa() {
        System.out.println("Constructor kosong dijalankan");
    }

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public Mahasiswa(String nim, String nama, String jurusan, int umur, String alamat) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.umur = umur;
        this.alamat = alamat;
    }

    public void createData() {
        String sql = "INSERT INTO mahasiswa VALUES "
                + "('" + nim + "','" + nama + "','" + jurusan + "',"
                + umur + ",'" + alamat + "')";
        
        System.out.println("SQL CREATE:");
        System.out.println(sql);
    }
    
    public String readData() {
        String sql = "SELECT * FROM mahasiswa";

        return sql;
    }

    public void updateData() {
        String sql = "UPDATE mahasiswa SET nama='" + nama
                + "' WHERE nim='" + nim + "'";

        System.out.println("SQL UPDATE:");
        System.out.println(sql);
    }

    public void deleteData() {
        String sql = "DELETE FROM mahasiswa WHERE nim='" + nim + "'";

        System.out.println("SQL DELETE:");
        System.out.println(sql);
    }

    public void tampilData() {
        System.out.println("NIM : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("Umur : " + umur);
        System.out.println("Alamat : " + alamat);
    }
}