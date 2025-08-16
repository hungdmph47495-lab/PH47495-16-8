import com.example.PH47495_16_8.SanPham;
import com.example.PH47495_16_8.SanPhamService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SanPhamServiceTest {
    private SanPhamService service;

    @BeforeEach
    void setUp() {
        service = new SanPhamService();
    }

    @Test
    void testThemSanPham_SoLuongNhoHon1() {
        SanPham sp = new SanPham("SP01", "Tivi", 2023, 5000000f, 0, "Điện tử");
        Assertions.assertFalse(service.themSanPham(sp));
    }

    @Test
    void testThemSanPham_SoLuongBang1() {
        SanPham sp = new SanPham("SP02", "Laptop", 2023, 15000000f, 1, "Công nghệ");
        Assertions.assertTrue(service.themSanPham(sp));
    }

    @Test
    void testThemSanPham_SoLuongHopLe() {
        SanPham sp = new SanPham("SP03", "Điện thoại", 2024, 10000000f, 50, "Công nghệ");
        Assertions.assertTrue(service.themSanPham(sp));
    }

    @Test
    void testThemSanPham_SoLuongBang100() {
        SanPham sp = new SanPham("SP04", "Máy giặt", 2022, 7000000f, 100, "Điện máy");
        Assertions.assertTrue(service.themSanPham(sp));
    }

    @Test
    void testThemSanPham_SoLuongLonHon100() {
        SanPham sp = new SanPham("SP05", "Tủ lạnh", 2022, 9000000f, 150, "Điện máy");
        Assertions.assertFalse(service.themSanPham(sp));
    }

    @Test
    void testThemSanPham_TrungMa() {
        SanPham sp1 = new SanPham("SP06", "Loa", 2023, 2000000f, 10, "Âm thanh");
        SanPham sp2 = new SanPham("SP06", "Loa khác", 2023, 2500000f, 20, "Âm thanh");
        service.themSanPham(sp1);
        Assertions.assertFalse(service.themSanPham(sp2));
    }

    @Test
    void testXoaSanPham_ThanhCong() {
        SanPham sp = new SanPham("SP07", "Camera", 2023, 3000000f, 5, "An ninh");
        service.themSanPham(sp);
        Assertions.assertTrue(service.xoaSanPham("SP07"));
        Assertions.assertEquals(0, service.getDanhSach().size());
    }

    @Test
    void testXoaSanPham_KhongTonTai() {
        Assertions.assertFalse(service.xoaSanPham("SP999"));
    }
}