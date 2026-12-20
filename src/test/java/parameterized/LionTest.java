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
    private final boolean expectException;

    public LionTest(String sex, boolean hasMane, boolean expectException) {
        this.sex = sex;
        this.hasMane = hasMane;
        this.expectException = expectException;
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
        if (expectException) {
            try {
                new Lion(sex, feline);
                fail("Ожидается исключение для невалидного значения параметра sex " + sex);
            } catch (Exception exception) {
                assertTrue(exception.getMessage().contains("Используйте допустимые значения"));
            }
        }
    }

    @Test
    public void getKittensInvokeFelineGetKittens() throws Exception {
        if (!expectException) {
            Lion lion = new Lion(sex, feline);
            lion.getKittens();
            Mockito.verify(feline, Mockito.times(1)).getKittens();
        }
    }

    @Test
    public void doesHaveManeTest() throws Exception {
        if (!expectException) {
            Lion lion = new Lion(sex, feline);
            assertEquals(hasMane, lion.doesHaveMane());
        }
    }

    @Test
    public void getFoodInvokeFelineGetFood () throws Exception {
        if (!expectException) {
            Lion lion = new Lion(sex, feline);
            lion.getFood();
            Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
        }
    }

}
