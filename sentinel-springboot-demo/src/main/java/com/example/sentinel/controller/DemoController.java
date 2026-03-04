package com.example.sentinel.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 演示控制器
 */
@RestController
public class DemoController {

    /**
     * 演示接口，使用Sentinel注解进行流控
     * @param name 名称
     * @return 响应信息
     */
    @GetMapping("/demo")
    @SentinelResource(value = "demo123", blockHandler = "blockHandler")
    public String demo(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello, " + name + "! This is a Sentinel Spring Boot demo.";
    }

    /**
     * 流控处理方法
     * @param name 名称
     * @param ex 阻塞异常
     * @return 流控响应
     */
    public String blockHandler(String name, BlockException ex) {
        return "Flow control triggered! Please try again later.";
    }

}
