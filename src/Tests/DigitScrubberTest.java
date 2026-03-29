package Tests;

import org.junit.Test;
import org.junit.Assert;
import Services.DigitScrubber;
import Interfaces.IScrubDigits;

public class DigitScrubberTest {

    private final IScrubDigits scrubber = new DigitScrubber();

    @Test
    public void testScrubDigits_NormalCase() {
        String input = "My number is 123456";
        String expected = "My number is XXXXXX";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubDigits_WithPrice() {
        String input = "I paid 50$ for 2 apples";
        String expected = "I paid 50$ for X apples";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubDigits_Mixed() {
        String input = "The 100$ item costs 20 units and 5$ shipping";
        String expected = "The 100$ item costs XX units and 5$ shipping";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubDigits_HardCase() {
        String input = "123 45$ 678$ 910";
        String expected = "XXX 45$ 678$ XXX";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubDigits_Concatenated() {
        String input = "45$123";
        String expected = "45$XXX";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubDigits_LargeNumber() {
        String input = "0000000000";
        String expected = "XXXXXXXXXX";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test(expected = NullPointerException.class)
    public void testScrubDigits_NullInput() {
        scrubber.scrub(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScrubDigits_EmptyInput() {
        scrubber.scrub("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScrubDigits_BlankInput() {
        scrubber.scrub("   ");
    }
}
