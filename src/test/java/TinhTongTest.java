import com.example.PH47495_16_8.TinhTong;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TinhTongTest {

    @Test
    void testTinhTongSoLe_N0() {
        Assertions.assertEquals(0, TinhTong.tinhTongSoLe(0));
    }

    @Test
    void testTinhTongSoLe_NAm() {
        Assertions.assertEquals(0, TinhTong.tinhTongSoLe(-5));
    }

    @Test
    void testTinhTongSoLe_One() {
        Assertions.assertEquals(1, TinhTong.tinhTongSoLe(1));
    }

    @Test
    void testTinhTongSoLe_NLeNho() {
        Assertions.assertEquals(4, TinhTong.tinhTongSoLe(4)); // 1+3=4
    }

    @Test
    void testTinhTongSoLe_NChanNho() {
        Assertions.assertEquals(9, TinhTong.tinhTongSoLe(5)); // 1+3+5=9
    }

}