public class MahasiswaAktif extends Mahasiswa {

    String semester;
    double ipk;

    public MahasiswaAktif(String nim, String nama, String jurusan,
            int umur, String alamat, String semester, double ipk) {

        super(nim, nama, jurusan, umur, alamat);

        this.semester = semester;
        this.ipk = ipk;
    }

    public void tampilSemester() {
        System.out.println("Semester : " + semester);
    }

    public void tampilIPK() {
        System.out.println("IPK : " + ipk);
    }
}