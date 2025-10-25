package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UniqueLetterDecoderTest {

    @Test
    void testExtractUniqueLetters_whiteSpace() {
        var input = " xxx yyy x    z   yy";
        var extracted = UniqueLetterDecoder.extractUniqueLetters(input);
        var expected = "z";
        assertEquals(expected, extracted);
    }

    @Test
    public void testExtractUniqueLetters_basicCase() {
        String input = "banana";
        String expected = "b";
        String actual = UniqueLetterDecoder.extractUniqueLetters(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUniqueLetters_allUnique() {
        String input = "abc";
        String expected = "abc";
        String actual = UniqueLetterDecoder.extractUniqueLetters(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUniqueLetters_noUnique() {
        String input = "aabbcc";
        String expected = "";
        String actual = UniqueLetterDecoder.extractUniqueLetters(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUniqueLetters_emptyInput() {
        String input = "";
        String expected = "";
        String actual = UniqueLetterDecoder.extractUniqueLetters(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUniqueLetters_specialCharacters() {
        String input = "a!b@c@a";
        String expected = "!bc";
        String actual = UniqueLetterDecoder.extractUniqueLetters(input);
        assertEquals(expected, actual);
    }
}