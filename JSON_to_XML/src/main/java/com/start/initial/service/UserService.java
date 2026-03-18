package com.start.initial.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.Map;

@Service
public class UserService {

    private final ObjectMapper mapper = new ObjectMapper();

    public String convert(String json) throws Exception {
        JsonNode root = mapper.readTree(json);
        return convertNode(root, null);
    }

    private String convertNode(JsonNode node, String name) {

        StringBuilder xml = new StringBuilder();

        if (node.isObject()) {

            if (name != null)
                xml.append("<object name=\"").append(name).append("\">");
            else
                xml.append("<object>");

            Iterator<Map.Entry<String, JsonNode>> fields = node.fields();

            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> entry = fields.next();
                xml.append(convertNode(entry.getValue(), entry.getKey()));
            }

            xml.append("</object>");
        }

        else if (node.isArray()) {

            xml.append("<array");
            if (name != null) xml.append(" name=\"").append(name).append("\"");
            xml.append(">");

            for (JsonNode item : node) {
                xml.append(convertNode(item, null));
            }

            xml.append("</array>");
        }

        else if (node.isTextual()) {

            xml.append("<string");
            if (name != null) xml.append(" name=\"").append(name).append("\"");
            xml.append(">").append(node.asText()).append("</string>");
        }

        else if (node.isNumber()) {

            xml.append("<number");
            if (name != null) xml.append(" name=\"").append(name).append("\"");
            xml.append(">").append(node.numberValue()).append("</number>");
        }

        else if (node.isBoolean()) {

            xml.append("<boolean");
            if (name != null) xml.append(" name=\"").append(name).append("\"");
            xml.append(">").append(node.booleanValue()).append("</boolean>");
        }

        else if (node.isNull()) {

            xml.append("<null");
            if (name != null) xml.append(" name=\"").append(name).append("\"");
            xml.append("/>");
        }

        return xml.toString();
    }
}