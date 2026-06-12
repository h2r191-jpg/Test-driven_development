package ru.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {
    private final Map<String, String> nameToNumber;
    private final Map<String, String> numberToName;

    public PhoneBook() {
        nameToNumber = new TreeMap<>();
        numberToName = new HashMap<>();
    }

    public int add(String name, String number) {
        if (nameToNumber.containsKey(name)) {
            return nameToNumber.size();
        }

        nameToNumber.put(name, number);
        numberToName.put(number, name);

        return nameToNumber.size();
    }

    public String findByNumber(String number) {
        return null;
    }

    public String findByName(String name) {
        return null;
    }

    public void printAllNames() {
    }

}
