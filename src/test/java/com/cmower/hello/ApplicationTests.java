package com.cmower.hello;

import com.cmower.hello.boot.HelloSpringBootApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest(classes = HelloSpringBootApplication.class)
public class ApplicationTests {


    @BeforeEach
    public void setUp() {
        // 在这进行初始化设置
    }

    @Test
    public void testPing() throws Exception {

    }

    @Test
    public void testHello() throws Exception {
    }
}