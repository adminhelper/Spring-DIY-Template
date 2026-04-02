package com.diy.framework.web;

import java.util.HashMap;
import java.util.Map;

public class Model {
    private final Map<String, Object> attribute = new HashMap<>();

    public void addAttribute(String name, Object value) {
        attribute.put(name, value);
    }

    public Map<String, Object> getAttribute() {
        return attribute;
    }

}
