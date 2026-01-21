package com.wipro.crms.util;

public class InvalidCrimeOperationException extends Exception {
    @Override
    public String toString() {
        return "Invalid crime operation";
    }
}