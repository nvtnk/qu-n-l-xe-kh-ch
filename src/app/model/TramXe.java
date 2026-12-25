package app.model;

public class TramXe {
    private final String maTram;
    private final String tenTram;
    private final String diaChi;
    private final String soDienThoai;
    private final String loaiTram;

    public TramXe(String maTram, String tenTram, String diaChi,
                  String soDienThoai, String loaiTram) {
        this.maTram = maTram;
        this.tenTram = tenTram;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
        this.loaiTram = loaiTram;
    }

    public String getMaTram() { return maTram; }
    public String getTenTram() { return tenTram; }
    public String getDiaChi() { return diaChi; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getLoaiTram() { return loaiTram; }
}
