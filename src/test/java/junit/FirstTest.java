package junit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstTest {
    @Test
    public void t1(){
        String expect = "test";
        String actual = "Test";
        expect = expect.toLowerCase();
        actual = actual.toLowerCase();
        assertEquals(expect, actual);
    }
}
