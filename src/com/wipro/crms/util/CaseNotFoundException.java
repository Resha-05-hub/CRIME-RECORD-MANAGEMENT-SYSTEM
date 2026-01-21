package com.wipro.crms.util;

public class CaseNotFoundException extends Exception {
    @Override
    public String toString() {
        return "Case not found";
    }
}