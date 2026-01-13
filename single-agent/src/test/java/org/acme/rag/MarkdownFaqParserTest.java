package org.acme.rag;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class MarkdownFaqParserTest {

    @Test
    public void shouldParseFAQs() throws IOException {
        String faqContent = Files.readString(Paths.get("src/main/resources", "flight_faq.txt"));

        Map<String, String> faqs = MarkdownFaqParser.parseFaq(faqContent);
        assertThat(faqs).hasSize(34);
    }

}
