package dev.himanshu.cloning.deepCloning.ObjectMapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapperCloning<T> {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T deepClone(T object, Class<T> clazz){

        try {
            String json = mapper.writeValueAsString(object);
            return mapper.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
