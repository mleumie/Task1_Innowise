package com.laptanovich.arraytask.validator;

import com.laptanovich.arraytask.validator.impl.ArrayValidatorImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrayValidatorImplTest {
    private static final Logger logger = LogManager.getLogger();
    private static final ArrayValidatorImpl validator = new ArrayValidatorImpl();

    @Test
    void isValid_validLine_returnsTrue() {
        String validLine = "1, 2, 3";
        boolean actual = validator.isValid(validLine);
        assertTrue(actual);
    }

    @Test
    void isValid_invalidLine_returnsFalse() {
        String invalidLine = "a, b, c";
        boolean actual = validator.isValid(invalidLine);
        assertFalse(actual);
    }
}