package org.sarquamon.javademos.threadsDemo.controller;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.javademos.threadsDemo.service.ThreadsDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/threads")
public class ThreadsDemoController {

    private ThreadsDemoService threadsDemoService;

    @Autowired
    public ThreadsDemoController(ThreadsDemoService threadsDemoService) {
        this.threadsDemoService = threadsDemoService;
    }

    @GetMapping("/helloFromThreadsDemo")
    public ResponseEntity<Object> helloFromThreadsDemo() {
        return threadsDemoService.helloFromThreadsDemo();
    }

    @GetMapping("/startConcurrencyDemo")
    public ResponseEntity<Object> startConcurrencyDemo() {
        return threadsDemoService.startConcurrencyDemo();
    }
}
