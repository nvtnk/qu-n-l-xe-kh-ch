package app.model;

public class TaiXe {
    private final String maTaiXe;
    private final String hoTen;
    private final String bangLai;
    private final String soDienThoai;
    private final String trangThaiLamViec;

    public TaiXe(String maTaiXe, String hoTen, String bangLai,
                 String soDienThoai, String trangThaiLamViec) {
        this.maTaiXe = maTaiXe;
        this.hoTen = hoTen;
        this.bangLai = bangLai;
        this.soDienThoai = soDienThoai;
        this.trangThaiLamViec = trangThaiLamViec;
    }

    public String getMaTaiXe() { return maTaiXe; }
    public String getHoTen() { return hoTen; }
    public String getBangLai() { return bangLai; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getTrangThaiLamViec() { return trangThaiLamViec; }
}
