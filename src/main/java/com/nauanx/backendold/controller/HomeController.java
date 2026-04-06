package com.nauanx.backendold.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
public class HomeController {

    @Value("${spring.application.name:backend-old}")
    private String appName;

    @Value("${server.port:8080}")
    private String serverPort;

    @GetMapping
    public Map<String, Object> home(HttpServletRequest request) throws UnknownHostException {
        InetAddress localHost = InetAddress.getLocalHost();

        Map<String, Object> serverInfo = new LinkedHashMap<>();
        serverInfo.put("hostname", localHost.getHostName());
        serverInfo.put("hostAddress", localHost.getHostAddress());
        serverInfo.put("port", serverPort);
        serverInfo.put("requestUrl", request.getRequestURL().toString());
        serverInfo.put("remoteAddr", request.getRemoteAddr());

        String baseUrl = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort();

        Map<String, Object> actuatorLinks = new LinkedHashMap<>();
        actuatorLinks.put("actuator",     baseUrl + "/actuator");
        actuatorLinks.put("health",       baseUrl + "/actuator/health");
        actuatorLinks.put("info",         baseUrl + "/actuator/info");
        actuatorLinks.put("metrics",      baseUrl + "/actuator/metrics");
        actuatorLinks.put("env",          baseUrl + "/actuator/env");
        actuatorLinks.put("beans",        baseUrl + "/actuator/beans");
        actuatorLinks.put("mappings",     baseUrl + "/actuator/mappings");
        actuatorLinks.put("loggers",      baseUrl + "/actuator/loggers");
        actuatorLinks.put("threaddump",   baseUrl + "/actuator/threaddump");
        actuatorLinks.put("heapdump",     baseUrl + "/actuator/heapdump");

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("application", appName);
        response.put("status", "UP");
        response.put("server", serverInfo);
        response.put("actuatorEndpoints", actuatorLinks);

        return response;
    }
}


