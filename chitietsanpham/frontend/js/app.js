// Trang chi tiết sản phẩm KSport - gọi API Spring Boot
// Dùng: index.html?ma=BD01   (mặc định BD01 nếu không có tham số)

const API_BASE = "http://localhost:8080/api";

class TrangChiTietSanPham {
  constructor(maSP) {
    this.maSP = maSP;
    this.sanPham = null;
    this.soLuong = 1;
    this.soLuongTrongGio = 0;

    this.qtyInput = document.getElementById("qty");
    this.btnMinus = document.getElementById("minus");
    this.btnPlus = document.getElementById("plus");
    this.btnAdd = document.getElementById("addCart");
    this.cartCount = document.getElementById("cartCount");
    this.toast = document.getElementById("toast");
  }

  async khoiTao() {
    this.ganSuKien();
    try {
      const res = await fetch(`${API_BASE}/san-pham/${encodeURIComponent(this.maSP)}`);
      if (!res.ok) {
        const loi = await res.json().catch(() => ({}));
        throw new Error(loi.message || "Không tải được sản phẩm");
      }
      this.sanPham = await res.json();
      this.hienThi();
    } catch (e) {
      this.baoLoi(e.message);
    }
  }

  hienThi() {
    const sp = this.sanPham;
    const giaTri = {
      ...sp,
      giaBan: this.dinhDangTien(sp.giaBan),
      thuongHieu: sp.thuongHieu || "—",
      kichThuoc: sp.kichThuoc || "—",
      mauSac: sp.mauSac || "—",
    };
    document.querySelectorAll("[data-field]").forEach((el) => {
      el.textContent = giaTri[el.dataset.field] ?? "—";
    });
    document.title = `KSport - ${sp.tenSP}`;

    document.getElementById("stockText").textContent = sp.conHang ? "Còn hàng" : "Hết hàng";
    document.getElementById("stockCount").textContent = sp.conHang
      ? `• Còn ${sp.soLuongTonKho} sản phẩm`
      : "";
    this.btnAdd.disabled = !sp.conHang;
    this.capNhatSoLuong();
  }

  ganSuKien() {
    this.btnMinus.addEventListener("click", () => this.doiSoLuong(-1));
    this.btnPlus.addEventListener("click", () => this.doiSoLuong(1));
    this.btnAdd.addEventListener("click", () => this.themVaoGio());
  }

  doiSoLuong(delta) {
    if (!this.sanPham) return;
    const moi = this.soLuong + delta;
    if (moi < 1 || moi > this.sanPham.soLuongTonKho) return;
    this.soLuong = moi;
    this.capNhatSoLuong();
  }

  capNhatSoLuong() {
    this.qtyInput.value = this.soLuong;
  }

  // Tạm thời giỏ hàng chỉ đếm ở phía giao diện; API giỏ hàng sẽ làm sau.
  themVaoGio() {
    if (!this.sanPham || !this.sanPham.conHang) return;
    this.soLuongTrongGio += this.soLuong;
    this.cartCount.textContent = this.soLuongTrongGio;
    this.toast.classList.add("show");
    setTimeout(() => this.toast.classList.remove("show"), 2000);
  }

  baoLoi(thongBao) {
    document.getElementById("productCard").style.display = "none";
    const box = document.getElementById("errorBox");
    box.textContent = thongBao;
    box.style.display = "block";
  }

  dinhDangTien(so) {
    return new Intl.NumberFormat("vi-VN").format(so) + " ₫";
  }
}

const ma = new URLSearchParams(location.search).get("ma") || "BD01";
new TrangChiTietSanPham(ma).khoiTao();
