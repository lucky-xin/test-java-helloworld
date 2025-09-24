package com.cmower.hello;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import com.cmower.hello.controller.HelloController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HelloController.class)
@ContextConfiguration(classes = com.cmower.hello.boot.HelloSpringBootApplication.class)
public class HelloControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        // 在这进行初始化设置
    }

    @Test
    public void testPing() throws Exception {
        mockMvc.perform(get("/hello/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("Pong!!!"));
    }

    @Test
    public void testHello() throws Exception {
        mockMvc.perform(get("/hello/hi"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World"));
    }
}