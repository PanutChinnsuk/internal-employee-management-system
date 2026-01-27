package com.project.infrastructure;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public final class StreamMapper {
    private StreamMapper() {
        super();
    }

    public static final <T,R> List<R> map(List<T> list,
                                       Function<T,R> function) {
        return list.stream()
                .filter(Objects::nonNull)
                .map(function).toList();

    }



}
