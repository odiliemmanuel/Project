package Ac;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AcTest {

    @Test
    public void testThatAcIsOn(){
        Ac ac = new Ac();
        assertEquals(0,ac.isOn());
    }

}
