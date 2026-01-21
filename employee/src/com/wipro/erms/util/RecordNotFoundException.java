package com.wipro.erms.util;

public class RecordNotFoundException extends Exception {

    @Override
    public String toString() {
        return "Required record not found.";
    }
}
