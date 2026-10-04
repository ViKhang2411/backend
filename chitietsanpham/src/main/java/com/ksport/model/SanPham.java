package com.ksport.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * Thực thể SanPham (mục 3.1 tài liệu Đồ án 1).
 * Chứa cả dữ liệu lẫn các hành vi nghiệp vụ liên quan đến sản phẩm
 * (kiểm tra còn hàng, kiểm tra có thể bán, kiểm tra số lượng mua...).
 */
@Entity
@Table(name = "SanPham")
public class SanPham {

    @Id
    @Column(name = "MaSP", length = 50)
    private String maSP;

    @Column(name = "TenSP", nullable = false)
    private String tenSP;

    @Column(name = "ThuongHieu", length = 100)
    private String thuongHieu;

    @Column(name = "LoaiDungCu", nullable = false, length = 100)
    private String loaiDungCu;

    @Column(name = "KichThuoc", length = 100)
    private String kichThuoc;

    @Column(name = "MauSac", length = 100)
    private String mauSac;

    @Column(name = "GiaNhap", nullable = false, precision = 15, scale = 2)
    private BigDecimal giaNhap = BigDecimal.ZERO;

    @Column(name = "GiaBan", nullable = false, precision = 15, scale = 2)
    private BigDecimal giaBan = BigDecimal.ZERO;

    @Column(name = "SoLuongTonKho", nullable = false)
    private int soLuongTonKho;

    @Enumerated(EnumType.STRING)
    @Column(name = "TrangThaiKinhDoanh", nullable = false, length = 30)
    private TrangThaiKinhDoanh trangThaiKinhDoanh = TrangThaiKinhDoanh.DangKinhDoanh;

    /** JPA yêu cầu constructor mặc định. */
    protected SanPham() {
    }

    // ------------------------- Hành vi nghiệp vụ -------------------------

    /** Sản phẩm còn đang được bán hay không. */
    public boolean dangKinhDoanh() {
        return trangThaiKinhDoanh == TrangThaiKinhDoanh.DangKinhDoanh;
    }

    /** Còn hàng khi tồn kho > 0. */
    public boolean conHang() {
        return soLuongTonKho > 0;
    }

    /** Có thể bán khi đang kinh doanh và còn hàng. */
    public boolean coTheBan() {
        return dangKinhDoanh() && conHang();
    }

    /** Kiểm tra số lượng khách muốn mua có đáp ứng được không. */
    public boolean duSoLuong(int soLuongMua) {
        return soLuongMua > 0 && soLuongMua <= soLuongTonKho;
    }

    // ------------------------- Getter -------------------------

    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public String getThuongHieu() {
        return thuongHieu;
    }

    public String getLoaiDungCu() {
        return loaiDungCu;
    }

    public String getKichThuoc() {
        return kichThuoc;
    }

    public String getMauSac() {
        return mauSac;
    }

    /** Giá nhập là thông tin nội bộ, không được đưa ra DTO cho khách hàng. */
    public BigDecimal getGiaNhap() {
        return giaNhap;
    }

    public BigDecimal getGiaBan() {
        return giaBan;
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public TrangThaiKinhDoanh getTrangThaiKinhDoanh() {
        return trangThaiKinhDoanh;
    }
}
