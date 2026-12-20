package parameterized;

import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class LionHasManeTest {

    private final String sex;
    private final boolean hasMane;

    public LionHasManeTest(String sex, boolean hasMane) {
        this.sex = sex;
        this.hasMane = hasMane;
    }

    Feline feline = Mockito.mock(Feline.class);

    @Parameterized.Parameters
    public static Object[][] getSex() {
        return new Object[][] {
                {"Самка", false},
                {"Самец", true}};
    }

    @Test
    public void doesHaveManeTest() throws Exception {
        Lion lion = new Lion(sex, feline);
        assertEquals(hasMane, lion.doesHaveMane());
    }

}
