package com.project.database.application;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public final class TestHelper {
    private TestHelper() {

    }

    public static final <T> void assertNotNullList(List<T> any) {
        assertTrue(any.stream().allMatch(Objects::nonNull));
    }

    public static final <K,V> void assertNotNullListMap(List<Map<K,V>> list) {
        assertTrue(list.stream().allMatch(Objects::nonNull));
        list.forEach(
                e -> assertTrue(e.values().stream().allMatch(Objects::nonNull))
        );
    }



}
