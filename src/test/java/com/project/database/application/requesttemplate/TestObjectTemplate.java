package com.project.database.application.requesttemplate;

import java.util.HashMap;
import java.util.Map;

public final class TestObjectTemplate {
    private TestObjectTemplate() {

    }

    public static final Map<String, Object> getUpdateMap() {
        return new HashMap<>();
    }
}
