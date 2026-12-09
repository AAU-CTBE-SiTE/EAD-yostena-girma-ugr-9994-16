package com.urica.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {

    public static void main(String[] args) {
        String gitUri = LocalConfigRepoInitializer.prepareGitUri();
        System.setProperty("spring.cloud.config.server.git.uri", gitUri);
        System.setProperty("spring.cloud.config.server.git.default-label", "main");
        SpringApplication.run(ConfigServerApplication.class, args);
    }

}
