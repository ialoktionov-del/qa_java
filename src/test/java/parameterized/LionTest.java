package parameterized;

import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class LionTest {

    private final String sex;
    private final boolean hasMane;

    public LionTest(String sex, boolean hasMane) {
        this.sex = sex;
        this.hasMane = hasMane;
    }

    Feline feline = Mockito.mock(Feline.class);

    @Parameterized.Parameters
    public static Object[][] getSex() {
        return new Object[][] {
                {"Самка", false, false},
                {"Самец", true, false},
                {"Мальчик", true, true}};
    }

    @Test
    public void lionConstructorThrowExceptionWhenInvalidSex() throws Exception {
        assertThrows(Exception.class, () -> new Lion("Мальчик", feline));
    }

    @Test
    public void getKittensInvokeFelineGetKittens() throws Exception {
        Lion lion = new Lion(sex, feline);
        lion.getKittens();
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @Test
    public void doesHaveManeTest() throws Exception {
        Lion lion = new Lion(sex, feline);
        assertEquals(hasMane, lion.doesHaveMane());
    }

    @Test
    public void getFoodInvokeFelineGetFood () throws Exception {
        Lion lion = new Lion(sex, feline);
        lion.getFood();
        Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
    }

}
