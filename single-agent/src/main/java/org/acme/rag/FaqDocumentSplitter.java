package org.acme.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.segment.TextSegment;

import java.util.List;
import java.util.Map;

public class FaqDocumentSplitter implements DocumentSplitter {

    public static final String ANSWER = "answer";

    @Override
    public List<TextSegment> split(Document document) {
        Map<String, String> faqs = MarkdownFaqParser.parseFaq(document.text());
        return faqs.entrySet()
                .stream()
                .map(e -> TextSegment
                        .from(e.getValue())
                )
                .toList();
    }
}
