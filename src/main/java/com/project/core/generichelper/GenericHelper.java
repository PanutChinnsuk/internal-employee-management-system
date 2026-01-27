package com.project.core.generichelper;

import java.util.Arrays;
import java.util.Objects;

public final class GenericHelper {
    private GenericHelper() {

    }

    public static boolean isStringMatched(String fromInput, String toMatch) {
        return Objects.equals(fromInput, toMatch);
    }

    public static boolean isNotNull(final Object... values) {
        return Arrays.stream(values).allMatch(Objects::nonNull);
    }


}
