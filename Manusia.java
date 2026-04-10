public class Manusia {
    private String nama;
    private boolean jenisKelamin; 
    private String nik;
    private boolean menikah;

    public Manusia(String nama, String nik, boolean jenisKelamin, boolean menikah) {
        this.nama = nama;
        this.nik = nik;
        this.jenisKelamin = jenisKelamin;
        this.menikah = menikah;
    }

    public String getNama() { return nama; }
    public String getNik() { return nik; }
    public boolean isJenisKelamin() { return jenisKelamin; }
    public boolean isMenikah() { return menikah; }

    public void setNama(String nama) { this.nama = nama; }
    public void setNik(String nik) { this.nik = nik; }
    public void setJenisKelamin(boolean jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public void setMenikah(boolean menikah) { this.menikah = menikah; }

    public double getTunjangan() {
        if (menikah) {
            if (jenisKelamin) return 25; 
            else return 20;             
        }
        return 15; 
    }

    public double getPendapatan() {
        return getTunjangan();
    }

    public String getJenisKelamin() {
        return jenisKelamin ? "Laki-laki" : "Perempuan";
    }

    @Override
    public String toString() {
        return "nama          : " + nama +
               "\nnik           : " + nik +
               "\njenisKelamin  : " + getJenisKelamin() +
               "\npendapatan    : " + getPendapatan();
    }
}
