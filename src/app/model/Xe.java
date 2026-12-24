package app.model;

public class Xe {
    private final String maXe, bienSo, loaiXe, tinhTrangXe;
    private final int soGhe;

    public Xe(String maXe, String bienSo, String loaiXe, int soGhe, String tinhTrangXe) {
        this.maXe = maXe;
        this.bienSo = bienSo;
        this.loaiXe = loaiXe;
        this.soGhe = soGhe;
        this.tinhTrangXe = tinhTrangXe;
    }
    public String getMaXe() { return maXe; }
    public String getBienSo() { return bienSo; }
    public String getLoaiXe() { return loaiXe; }
    public int getSoGhe() { return soGhe; }
    public String getTinhTrangXe() { return tinhTrangXe; }
}
