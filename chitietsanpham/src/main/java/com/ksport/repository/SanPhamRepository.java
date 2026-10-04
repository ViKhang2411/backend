package com.ksport.repository;

import com.ksport.model.SanPham;
import com.ksport.model.TrangThaiKinhDoanh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, String> {

    /** Tìm sản phẩm theo mã và trạng thái kinh doanh (ẩn sản phẩm đã ngừng bán). */
    Optional<SanPham> findByMaSPAndTrangThaiKinhDoanh(String maSP, TrangThaiKinhDoanh trangThai);
}
