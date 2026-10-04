package com.ksport.dto;

import com.ksport.model.SanPham;

import java.math.BigDecimal;

/**
 * Dữ liệu chi tiết sản phẩm trả về cho trang chi tiết.
 * Cố ý KHÔNG có GiaNhap (thông tin nội bộ của cửa hàng).
 */
public record SanPhamChiTietResponse(
        String maSP,
        String tenSP,
        String thuongHieu,
        String loaiDungCu,
        String kichThuoc,
        String mauSac,
        BigDecimal giaBan,
        int soLuongTonKho,
        boolean conHang,
        String trangThaiKinhDoanh
) {
    /** Chuyển entity thành DTO. */
    public static SanPhamChiTietResponse tuEntity(SanPham sp) {
        return new SanPhamChiTietResponse(
                sp.getMaSP(),
                sp.getTenSP(),
                sp.getThuongHieu(),
                sp.getLoaiDungCu(),
                sp.getKichThuoc(),
                sp.getMauSac(),
                sp.getGiaBan(),
                sp.getSoLuongTonKho(),
                sp.conHang(),
                sp.getTrangThaiKinhDoanh().name()
        );
    }
}
