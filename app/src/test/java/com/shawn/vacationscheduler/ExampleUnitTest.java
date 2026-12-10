package com.shawn.vacationscheduler;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void validDate_returnsTrue() {
        boolean result = DateValidationUtil.isValidDate("06/13/2027");

        assertTrue(result);
    }

    @Test
    public void invalidDate_returnsFalse() {
        boolean result = DateValidationUtil.isValidDate("06/31/2027");

        assertFalse(result);
    }
}