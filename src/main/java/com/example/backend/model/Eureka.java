package com.example.backend.model;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "sentinel.eureka")
public class Eureka {

    private List<EurekaEnvironment> environments;

    public List<EurekaEnvironment> getEnvironments() {
        return environments;
    }

    public List<String> getEnvironmentList(){
        return environments.stream().map(EurekaEnvironment::getName).toList();
    }

    public void setEnvironments(List<EurekaEnvironment> environments) {
        this.environments = environments;
    }

    @Override
    public String toString() {
        return "Eureka{" +
                "environments=" + environments +
                '}';
    }
}