package com.example.gatheraction.dto;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 位置信息自定义反序列化器
 * 处理position字段可能是字符串或对象的情况
 */
public class PositionDeserializer extends JsonDeserializer<Map<String, Object>> {

    @Override
    public Map<String, Object> deserialize(JsonParser p, DeserializationContext ctxt) 
            throws IOException, JsonProcessingException {
        
        JsonNode node = p.getCodec().readTree(p);
        Map<String, Object> result = new HashMap<>();
        
        if (node.isTextual()) {
            // 如果是字符串（如"位置获取失败"），将其作为错误信息存储
            result.put("error", node.asText());
            result.put("latitude", null);
            result.put("longitude", null);
        } else if (node.isObject()) {
            // 如果是对象，正常解析
            node.fields().forEachRemaining(entry -> {
                JsonNode value = entry.getValue();
                if (value.isTextual()) {
                    result.put(entry.getKey(), value.asText());
                } else if (value.isNumber()) {
                    result.put(entry.getKey(), value.asDouble());
                } else if (value.isBoolean()) {
                    result.put(entry.getKey(), value.asBoolean());
                } else if (value.isNull()) {
                    result.put(entry.getKey(), null);
                } else {
                    result.put(entry.getKey(), value.toString());
                }
            });
        } else if (node.isNull()) {
            // 如果是null，返回null
            return null;
        } else {
            // 其他情况，转为字符串存储
            result.put("error", node.toString());
        }
        
        return result;
    }
}
