package com.wipro.erms.util;

public class InvalidUpdateException extends Exception {

    @Override
    public String toString() {
        return "Invalid update data.";
    }
}
