package br.com.pix.support;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public final class JsonUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    private JsonUtils() {
    }

    public static String prettyJson(String content) {
        if (content == null || content.isBlank()) {
            return "";
        }

        try {
            Object json = MAPPER.readValue(content, Object.class);
            return MAPPER.writeValueAsString(json);
        } catch (Exception e) {
            return content;
        }
    }

    public static boolean isJson(String content) {
        if (content == null || content.isBlank()) {
            return false;
        }

        try {
            MAPPER.readTree(content);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
