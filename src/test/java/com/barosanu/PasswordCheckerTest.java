package com.barosanu;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit tests for PasswordChecker class
 */
public class PasswordCheckerTest {
    
    private PasswordChecker passwordChecker;
    
    @BeforeEach
    public void setUp() {
        passwordChecker = new PasswordChecker();
    }
    
    // Tests for checkPassword() method
    
    @Test
    @DisplayName("Valid password should return true")
    public void testValidPassword() {
        assertTrue(passwordChecker.checkPassword("ValidPass1!"));
    }
    
    @Test
    @DisplayName("Password too short should return false")
    public void testPasswordTooShort() {
        assertFalse(passwordChecker.checkPassword("Short1!"));
    }
    
    @Test
    @DisplayName("Password too long should return false")
    public void testPasswordTooLong() {
        assertFalse(passwordChecker.checkPassword("ThisPasswordIsTooLong1!"));
    }
    
    @Test
    @DisplayName("Password without uppercase should return false")
    public void testPasswordWithoutUppercase() {
        assertFalse(passwordChecker.checkPassword("lowercase1!"));
    }
    
    @Test
    @DisplayName("Password without lowercase should return false")
    public void testPasswordWithoutLowercase() {
        assertFalse(passwordChecker.checkPassword("UPPERCASE1!"));
    }
    
    @Test
    @DisplayName("Password without digit should return false")
    public void testPasswordWithoutDigit() {
        assertFalse(passwordChecker.checkPassword("NoDigits!"));
    }
    
    @Test
    @DisplayName("Password without special character should return false")
    public void testPasswordWithoutSpecialChar() {
        assertFalse(passwordChecker.checkPassword("NoSpecial1"));
    }
    
    @Test
    @DisplayName("Minimum valid password (8 chars) should return true")
    public void testMinimumValidPassword() {
        assertTrue(passwordChecker.checkPassword("Valid1!a"));
    }
    
    @Test
    @DisplayName("Maximum valid password (20 chars) should return true")
    public void testMaximumValidPassword() {
        assertTrue(passwordChecker.checkPassword("ValidPassword1234!@#"));
    }
    
    // Tests for checkPasswordAndThrowReason() method
    
    @Test
    @DisplayName("Valid password should return true and not throw")
    public void testValidPasswordWithException() {
        assertTrue(passwordChecker.checkPasswordAndThrowReason("ValidPass1!"));
    }
    
    @Test
    @DisplayName("Password too short should throw with correct message")
    public void testPasswordTooShortThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> passwordChecker.checkPasswordAndThrowReason("Short1!")
        );
        assertEquals("Password must be at least 8 characters long", exception.getMessage());
    }
    
    @Test
    @DisplayName("Password too long should throw with correct message")
    public void testPasswordTooLongThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> passwordChecker.checkPasswordAndThrowReason("ThisPasswordIsTooLong1!")
        );
        assertEquals("Password must be at most 20 characters long", exception.getMessage());
    }
    
    @Test
    @DisplayName("Password without uppercase should throw with correct message")
    public void testPasswordWithoutUppercaseThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> passwordChecker.checkPasswordAndThrowReason("lowercase1!")
        );
        assertEquals("Password must contain at least one uppercase letter", exception.getMessage());
    }
    
    @Test
    @DisplayName("Password without lowercase should throw with correct message")
    public void testPasswordWithoutLowercaseThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> passwordChecker.checkPasswordAndThrowReason("UPPERCASE1!")
        );
        assertEquals("Password must contain at least one lowercase letter", exception.getMessage());
    }
    
    @Test
    @DisplayName("Password without digit should throw with correct message")
    public void testPasswordWithoutDigitThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> passwordChecker.checkPasswordAndThrowReason("NoDigits!")
        );
        assertEquals("Password must contain at least one digit", exception.getMessage());
    }
    
    @Test
    @DisplayName("Password without special character should throw with correct message")
    public void testPasswordWithoutSpecialCharThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> passwordChecker.checkPasswordAndThrowReason("NoSpecial1")
        );
        assertEquals("Password must contain at least one special character", exception.getMessage());
    }
    
    @Test
    @DisplayName("Test various special characters are accepted")
    public void testVariousSpecialCharacters() {
        assertTrue(passwordChecker.checkPassword("ValidPass1!"));
        assertTrue(passwordChecker.checkPassword("ValidPass1@"));
        assertTrue(passwordChecker.checkPassword("ValidPass1#"));
        assertTrue(passwordChecker.checkPassword("ValidPass1$"));
        assertTrue(passwordChecker.checkPassword("ValidPass1%"));
        assertTrue(passwordChecker.checkPassword("ValidPass1^"));
        assertTrue(passwordChecker.checkPassword("ValidPass1&"));
        assertTrue(passwordChecker.checkPassword("ValidPass1*"));
        assertTrue(passwordChecker.checkPassword("ValidPass1("));
        assertTrue(passwordChecker.checkPassword("ValidPass1)"));
    }
}

// Made with Bob
