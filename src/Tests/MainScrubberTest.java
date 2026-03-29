package Tests;

import org.junit.Test;
import org.junit.Before;
import org.junit.Assert;
import static org.mockito.Mockito.*;

import Interfaces.IScrubDigits;
import Interfaces.IScrubEmails;
import Services.MainScrubber;
import Models.ScrubMode;

public class MainScrubberTest {

    private IScrubDigits mockDigitScrubber;
    private IScrubEmails mockEmailScrubber;
    private MainScrubber mainScrubber;

    @Before
    public void setUp() {
        mockDigitScrubber = mock(IScrubDigits.class);
        mockEmailScrubber = mock(IScrubEmails.class);
        mainScrubber = new MainScrubber(mockDigitScrubber, mockEmailScrubber);
    }

    @Test
    public void testMainScrubber_OnlyDigits_CallsDigitScrubber() {
        String input = "My number 123";
        when(mockDigitScrubber.scrub(input)).thenReturn("My number XXX");

        String result = mainScrubber.scrub(input, ScrubMode.ONLY_DIGITS);

        Assert.assertEquals("My number XXX", result);
        verify(mockDigitScrubber, times(1)).scrub(input);
        verifyZeroInteractions(mockEmailScrubber);
    }

    @Test
    public void testMainScrubber_OnlyEmails_CallsEmailScrubber() {
        String input = "test@abc.com";
        when(mockEmailScrubber.scrub(input)).thenReturn("[EMAIL_HIDDEN]");

        String result = mainScrubber.scrub(input, ScrubMode.ONLY_EMAILS);

        Assert.assertEquals("[EMAIL_HIDDEN]", result);
        verify(mockEmailScrubber, times(1)).scrub(input);
        verifyZeroInteractions(mockDigitScrubber);
    }

    @Test
    public void testMainScrubber_FullScrubbing_CallsBoth() {
        String input = "Email test@abc.com, digits 123";
        String digitsScrubbed = "Email test@abc.com, digits XXX";
        String fullyScrubbed = "Email [EMAIL_HIDDEN], digits XXX";

        when(mockDigitScrubber.scrub(input)).thenReturn(digitsScrubbed);
        when(mockEmailScrubber.scrub(digitsScrubbed)).thenReturn(fullyScrubbed);

        String result = mainScrubber.scrub(input, ScrubMode.FULL_SCRUBBING);

        Assert.assertEquals(fullyScrubbed, result);
        verify(mockDigitScrubber, times(1)).scrub(input);
        verify(mockEmailScrubber, times(1)).scrub(digitsScrubbed);
    }

    @Test
    public void testMainScrubber_ComplexFullScrub() {
        String input = "Pay 50$ to admin@test.com for 3 items. Code: 123456.";
        String intermediate = "Pay 50$ to admin@test.com for X items. Code: XXXXXX.";
        String expected = "Pay 50$ to [EMAIL_HIDDEN] for X items. Code: XXXXXX.";
        
        when(mockDigitScrubber.scrub(input)).thenReturn(intermediate);
        when(mockEmailScrubber.scrub(intermediate)).thenReturn(expected);

        String result = mainScrubber.scrub(input, ScrubMode.FULL_SCRUBBING);
        Assert.assertEquals(expected, result);
        
        verify(mockDigitScrubber).scrub(input);
        verify(mockEmailScrubber).scrub(intermediate);
    }

    @Test(expected = NullPointerException.class)
    public void testMainScrubber_NullInput() {
        mainScrubber.scrub(null, ScrubMode.ONLY_DIGITS);
    }

    @Test(expected = NullPointerException.class)
    public void testMainScrubber_NullMode() {
        mainScrubber.scrub("some input", null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMainScrubber_BlankInput() {
        mainScrubber.scrub("   ", ScrubMode.FULL_SCRUBBING);
    }
}
