package com.orangehrm.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.orangehrm.models.EmployeeData;
import com.orangehrm.models.LoginData;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/** Reads test data from testData.json (src/test/resources) using Jackson. */
public final class JsonDataReader {

    private static final String DATA_FILE = "testData.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final JsonNode ROOT = load();

    private JsonDataReader() {
    }

    private static JsonNode load() {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream(DATA_FILE)) {
            if (in == null) {
                throw new IllegalStateException(
                        DATA_FILE + " was not found on the classpath (expected in src/test/resources)");
            }
            return MAPPER.readTree(in);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read " + DATA_FILE, e);
        }
    }

    private static JsonNode section(String name) {
        JsonNode node = ROOT.get(name);
        if (node == null || node.isNull()) {
            throw new IllegalStateException("Section '" + name + "' is missing in " + DATA_FILE);
        }
        return node;
    }

    public static LoginData getValidLogin() {
        return MAPPER.convertValue(section("validLogin"), LoginData.class);
    }

    public static EmployeeData getEmployee(String sectionName) {
        return MAPPER.convertValue(section(sectionName), EmployeeData.class);
    }

    public static List<LoginData> getInvalidLogins() {
        return MAPPER.convertValue(section("invalidLogins"), new TypeReference<List<LoginData>>() {
        });
    }
}
