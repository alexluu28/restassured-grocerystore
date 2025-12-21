package com.ecommerce.api.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.File;
import java.io.IOException;
import java.util.List;

import java.util.List;

public class JsonDataReader {

    public static <T> List<T> getDataReader(String filePath,Class<T> type) throws IOException {
        //jackson object
        ObjectMapper mapper = new ObjectMapper();

        //collectiontype
        CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, type);

        //convert
        List<T> data = mapper.readValue(new File(filePath),listType);

        //return
        return data;

    }
}
