package ru.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PhoneBookTest {
    private PhoneBook phoneBook;

    @BeforeEach
    void setUp() {
        phoneBook = new PhoneBook();
    }

    @Test
    void testAddReturnsCountAfterAddingFirstContact() {
        int count = phoneBook.add("Иван", "123456");
        assertEquals(1, count);
    }

    @Test
    void testAddReturnsCountAfterAddingMultipleContacts() {
        phoneBook.add("Иван", "123456");
        int count = phoneBook.add("Петр", "789012");
        assertEquals(2, count);
    }

    @Test
    void testAddDoesNotAddDuplicateNames() {
        phoneBook.add("Иван", "123456");
        int count = phoneBook.add("Иван", "999999");
        assertEquals(1, count);
    }

    @Test
    void testAddWithDifferentNumbersSameName() {
        phoneBook.add("Иван", "123456");
        phoneBook.add("Петр", "789012");
        int count = phoneBook.add("Иван", "999999");
        assertEquals(2, count);
    }
}
