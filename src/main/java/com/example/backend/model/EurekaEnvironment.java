package com.example.backend.model;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "sentinel.eureka")
public class EurekaEnvironment {

    private String name;
    private String eurekaUrl;
    private String dummyDataSourceFileName;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEurekaUrl() {
        return eurekaUrl;
    }

    public void setEurekaUrl(String eurekaUrl) {
        this.eurekaUrl = eurekaUrl;
    }

    public String getDummyDataSourceFileName() {
        return dummyDataSourceFileName;
    }

    public void setDummyDataSourceFileName(String dummyDataSourceFileName) {
        this.dummyDataSourceFileName = dummyDataSourceFileName;
    }

    @Override
    public String toString() {
        return "EurekaEnvironment{" +
                "name='" + name + '\'' +
                ", eurekaUrl='" + eurekaUrl + '\'' +
                ", dummyDataSourceFileName='" + dummyDataSourceFileName + '\'' +
                '}';
    }
}
