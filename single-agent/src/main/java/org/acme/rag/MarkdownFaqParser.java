package org.acme.rag;

import com.vladsch.flexmark.ast.ListItem;
import com.vladsch.flexmark.ast.OrderedList;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.util.ast.TextCollectingVisitor;
import jakarta.inject.Singleton;

import java.util.LinkedHashMap;
import java.util.Map;

public class MarkdownFaqParser {

    public static Map<String, String> parseFaq(String markdown) {
        Parser parser = Parser.builder().build();
        Node document = parser.parse(markdown);

        Map<String, String> faqMap = new LinkedHashMap<>();
        TextCollectingVisitor textVisitor = new TextCollectingVisitor();

        for (Node node = document.getFirstChild(); node != null; node = node.getNext()) {

            // Look for ordered lists (1. Question)
            if (node instanceof OrderedList orderedList) {

                for (Node itemNode = orderedList.getFirstChild();
                     itemNode != null;
                     itemNode = itemNode.getNext()) {

                    if (!(itemNode instanceof ListItem listItem)) {
                        continue;
                    }

                    String question = null;
                    StringBuilder answer = new StringBuilder();

                    for (Node child = listItem.getFirstChild();
                         child != null;
                         child = child.getNext()) {

                        String text = textVisitor.collectAndGetText(child).trim();
                        if (text.isEmpty()) continue;

                        if (question == null) {
                            question = text;
                        } else {
                            answer.append(text).append("\n\n");
                        }
                    }

                    if (question != null) {
                        faqMap.put(question, answer.toString().trim());
                    }
                }
            }
        }
        return faqMap;
    }
}
