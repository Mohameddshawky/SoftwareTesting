package Tests;

import org.junit.Test;
import org.junit.Assert;
import Services.EmailScrubber;
import Interfaces.IScrubEmails;

public class EmailScrubberTest {

    private final IScrubEmails scrubber = new EmailScrubber();

    @Test
    public void testScrubEmails_NormalCase() {
        String input = "Contact me at john.doe@example.com";
        String expected = "Contact me at [EMAIL_HIDDEN]";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubEmails_MultipleEmails() {
        String input = "Emails: a@b.com and x@y.org";
        String expected = "Emails: [EMAIL_HIDDEN] and [EMAIL_HIDDEN]";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubEmails_WithParentheses() {
        String input = "Contact (john.doe@example.com) now";
        String expected = "Contact ([EMAIL_HIDDEN]) now";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubEmails_ComplexDomain() {
        String input = "user.name@sub.domain.co.uk";
        String expected = "[EMAIL_HIDDEN]";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testScrubEmails_Delimiters() {
        String input = "a@b.com,c@d.com;e@f.com";
        String expected = "[EMAIL_HIDDEN],[EMAIL_HIDDEN];[EMAIL_HIDDEN]";
        Assert.assertEquals(expected, scrubber.scrub(input));
    }

    @Test(expected = NullPointerException.class)
    public void testScrubEmails_NullInput() {
        scrubber.scrub(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScrubEmails_EmptyInput() {
        scrubber.scrub("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testScrubEmails_BlankInput() {
        scrubber.scrub("   ");
    }
}
