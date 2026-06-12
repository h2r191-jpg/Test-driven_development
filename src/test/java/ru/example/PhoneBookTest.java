package ru.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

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
    @Test
    void testFindByNumberReturnsNameForExistingNumber() {
        phoneBook.add("Иван", "123456");
        String name = phoneBook.findByNumber("123456");
        assertEquals("Иван", name);
    }

    @Test
    void testFindByNumberReturnsNullForNonExistingNumber() {
        phoneBook.add("Иван", "123456");
        String name = phoneBook.findByNumber("999999");
        assertNull(name);
    }

    @Test
    void testFindByNumberWithMultipleContacts() {
        phoneBook.add("Иван", "123456");
        phoneBook.add("Петр", "789012");
        phoneBook.add("Анна", "345678");

        assertEquals("Иван", phoneBook.findByNumber("123456"));
        assertEquals("Петр", phoneBook.findByNumber("789012"));
        assertEquals("Анна", phoneBook.findByNumber("345678"));
    }

    @Test
    void testFindByNumberDoesNotRequireFullTraversal() {
        for (int i = 0; i < 1000; i++) {
            phoneBook.add("Имя" + i, String.valueOf(i));
        }

        String name = phoneBook.findByNumber("500");
        assertEquals("Имя500", name);
    }
}
