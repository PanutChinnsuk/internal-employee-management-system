package com.project.infrastructure;

import com.project.core.exception.NotFound;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Objects;

public final class CollectionHelper {



    private CollectionHelper() {

    }



    public static void validatePage(final Page<?> page) {
        Objects.requireNonNull(page, "Page is null.");

        if (page.isEmpty()) {
            throw new NotFound("Page is empty.");
        }
    }

    public static void validateList(final List<?> list) {
        Objects.requireNonNull(list, "List<?> list cannot be null.");


        if (list.isEmpty()) {
            throw new NotFound("List is empty.");
        }
    }





}
