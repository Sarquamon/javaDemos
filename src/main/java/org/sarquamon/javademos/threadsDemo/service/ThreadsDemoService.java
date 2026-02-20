package org.sarquamon.javademos.threadsDemo.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class ThreadsDemoService {

    private final String tempString = "Salo";
    private boolean secondRunnerStart = false;

//    private ThreadsDemoRepository threadsDemoRepository;

//    @Autowired
//    public ThreadsDemoService(ThreadsDemoRepository threadsDemoRepository) {
//        this.threadsDemoRepository = threadsDemoRepository;
//    }

    public ResponseEntity<Object> helloFromThreadsDemo() {
        return new ResponseEntity<>(Map.of("message", "Hello from threads demo"), HttpStatus.OK);
    }

    public ResponseEntity<Object> startConcurrencyDemo() {

        Thread runnerOneThread = new Thread(() -> {
            runnerOne();
        });

        Thread runnerTwoThread = new Thread(() -> {
            runnerTwo();
        });

        runnerOneThread.start();
        runnerTwoThread.start();

        return new ResponseEntity<>(Map.of("message", "Hello from threads demo"), HttpStatus.OK);
    }

    public void runnerOne() {
        synchronized (tempString) {
            log.info("Runner 1: Starting my run");
            secondRunnerStart = true;
            tempString.notify();
            log.info("Runner 1: passing the stick");
        }
    }

    public void runnerTwo() {
        synchronized (tempString) {
            while (!secondRunnerStart) {
                try {
                    tempString.wait();
                } catch (InterruptedException e) {
                    log.error("Error running second runner");
                }
            }
            log.info("Runner 2: Running to finish line");
        }
    }
}
