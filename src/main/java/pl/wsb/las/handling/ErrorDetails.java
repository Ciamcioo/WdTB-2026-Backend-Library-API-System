package pl.wsb.las.handling;


import java.util.HashMap;
import java.util.Map;

public class ErrorDetails {
    private final Map<String, String> errorFields = new HashMap<>();

    public void addErrorField(String name, String value) {
       errorFields.put(name, value);
    }

    public Map<String, String> getErrorFields() {
       return Map.copyOf(errorFields);
    }
}
