package com.cmower.hello.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloController
 *
 * @author chaoxin.lu
 * @version V 1.0
 * @since 2021-01-22
 */
@RestController
@RequestMapping("/hello")
public class HelloController {


    /**
     * Handles the ping request.
     *
     * @return A string response indicating the server is alive.
     */
    @GetMapping("/ping")
    public String ping() {
        return "Pong!!!";
    }

    /**
     * Handles the hello request.
     *
     * @return A greeting message.
     */
    @GetMapping("/hi")
    public String hello() {
        return "Hello World";
    }
}
