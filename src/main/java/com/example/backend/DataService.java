package com.example.backend;

import com.example.backend.model.Eureka;
import com.example.backend.model.EurekaRecord;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@Service
public class DataService {

    @Autowired
    private Eureka eureka;

    @Value("classpath:eureka-sample-response")
    Resource resourceFile;

    public JsonNode getData() {
        final JsonNode fileData = getFileData();
        System.out.println("Data: " + fileData);
        return fileData;
    }

    private JsonNode getFileData() {
        try {
            return new ObjectMapper().readTree(resourceFile.getFile());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<EurekaRecord> getDataList(){
        System.out.println(eureka);
        JsonNode data = getData();
        ArrayNode application = (ArrayNode) data.get("applications").get("application");

        return StreamSupport.stream(application.spliterator(), false)
                .map(jsonNode -> {
                    System.out.println("JsonNode: " + jsonNode);
                    return new EurekaRecord(System.currentTimeMillis()+"-id", jsonNode.get("name").asText(), jsonNode.get("instance").size());
                })
                .toList();
    }

    public List<String> getEnvironmentList(){
        return eureka.getEnvironmentList();
    }
}