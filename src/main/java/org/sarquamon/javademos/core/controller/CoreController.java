package org.sarquamon.javademos.core.controller;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.javademos.threadsDemo.service.ThreadsDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@Slf4j
@RestController
@RequestMapping(value = {"/", "/core"})
public class CoreController {
    @GetMapping("/health")
    public ResponseEntity<Object> health() {
        HashMap<String, String> responseBody = new HashMap<>();
        responseBody.put("message", "healthy");
        return new ResponseEntity<Object>(responseBody, HttpStatus.OK);
    }
}
