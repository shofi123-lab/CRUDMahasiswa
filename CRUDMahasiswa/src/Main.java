public class Main {

    public static void main(String[] args) {

        Mahasiswa mhs1 = new Mahasiswa();

        mhs1.nim = "2465564787";
        mhs1.nama = "Zeslin";
        mhs1.jurusan = "Sistem Informasi";
        mhs1.umur = 20;
        mhs1.alamat = "Banjarbaru";

        mhs1.tampilData();
        System.out.println();

        Mahasiswa mhs2 = new Mahasiswa("2410020046", "Shofi Qolbia");

        mhs2.jurusan = "Sistem Informasi";
        mhs2.umur = 20;
        mhs2.alamat = "Banjarbaru";

        mhs2.tampilData();
        mhs2.createData();

        System.out.println(mhs2.readData());

        mhs2.updateData();
        mhs2.deleteData();

        System.out.println();

        Mahasiswa mhs3 = new Mahasiswa(
                "245453142",
                "Lea",
                "Sistem Informasi",
                21,
                "Landasan Ulin"
        );

        mhs3.tampilData();

        System.out.println();

        MahasiswaAktif aktif = new MahasiswaAktif(
                "2467554564",
                "Raka",
                "Teknologi Informatika",
                21,
                "Martapura",
                "Semester 4",
                3.75
        );

        aktif.tampilData();
        aktif.tampilSemester();
        aktif.tampilIPK();

        aktif.createData();
        System.out.println(aktif.readData());
        aktif.updateData();
        aktif.deleteData();
    }
}