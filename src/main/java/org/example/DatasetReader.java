package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class DatasetReader {
    public static String readFromResource(String resourcePath) throws IOException {
        try (InputStream inputStream = DatasetReader.class.getResourceAsStream(resourcePath)) {
            if  (inputStream == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8).trim();
        }
    }
}
