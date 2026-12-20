package parameterized;

import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class FelineGetNKittensTest {

    private final int numberOfKittens;

    public FelineGetNKittensTest(int numberOfKittens) {
        this.numberOfKittens = numberOfKittens;
    }

    Feline feline = Mockito.spy(new Feline());

    @Parameterized.Parameters
    public static Object[][] getNKittens() {
        return new Object[][] {{-5}, {-1}, {0}, {1}, {2}, {3}, {6}};
    }

    @Test
    public void getKittensWithNReturnN() {
        assertEquals(numberOfKittens, feline.getKittens(numberOfKittens));
    }

}
