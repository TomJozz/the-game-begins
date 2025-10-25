package org.example;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class DatasetReaderTest {

    @Test
    void testReadFromResource_shouldFail() throws IOException {
        var fileContent = DatasetReader.readFromResource("/hyperskill-dataset.txt");
        assertNotNull(fileContent);
        assertFalse(fileContent.isBlank(), "file content should not be blank");
    }
}