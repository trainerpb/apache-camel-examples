package com.soham.selfteaching.camel;

public class UpperCaseMessageConverter {
    // a method to convert a message to uppercase
    public String convertToUpperCase(String message) {
        if (message == null) {
            return null;
        }
        return message.toUpperCase();
    }
}
