package org.sarquamon.javademos.threadsDemo.service;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.javademos.threadsDemo.repository.ThreadsDemoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class ThreadsDemoService {

//    private ThreadsDemoRepository threadsDemoRepository;

//    @Autowired
//    public ThreadsDemoService(ThreadsDemoRepository threadsDemoRepository) {
//        this.threadsDemoRepository = threadsDemoRepository;
//    }

    public ResponseEntity<Object> startThreadsDemo() {
        return new ResponseEntity<>(Map.of("message", "Hello from threads demo"), HttpStatus.OK);
    }
}
