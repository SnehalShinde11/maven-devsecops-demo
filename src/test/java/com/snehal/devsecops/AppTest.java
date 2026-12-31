package com.snehal.devsecops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class AppTest {

    @Test
    void applicationShouldStartWithoutException() {

        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
