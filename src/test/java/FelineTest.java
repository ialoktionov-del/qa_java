import com.example.Feline;
import org.junit.Test;
import static org.junit.Assert.*;

public class FelineTest {

    @Test
    public void eatMeatInvokeGetFood() throws Exception {
        Feline feline = new Feline();
        assertEquals(feline.getFood("Хищник"), feline.eatMeat());
    }

    @Test
    public void getFamily() {
        Feline feline = new Feline();
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittensNoParamInvokeGetKittensWith1() {
        Feline feline = new Feline();
        assertEquals(1, feline.getKittens());
    }

}
