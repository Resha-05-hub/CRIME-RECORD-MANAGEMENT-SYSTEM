package com.wipro.crms.util;

public class SuspectNotFoundException extends Exception {
    @Override
    public String toString() {
        return "Suspect not found";
    }
}