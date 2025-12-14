
package com.yash.meditrack.util;

import com.yash.meditrack.exception.InvalidDataException;

public class Validator {

    public static void requireNonEmpty(String value, String field) {
        if (value == null || value.isBlank())
            throw new InvalidDataException(field + " cannot be empty");
    }

    public static void requirePositive(int value, String field) {
        if (value <= 0)
            throw new InvalidDataException(field + " must be positive");
    }

    public static void requireNonNull(Object obj, String field) {
        if (obj == null)
            throw new InvalidDataException(field + " cannot be null");
    }
}
