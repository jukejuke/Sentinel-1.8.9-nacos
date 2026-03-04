package com.example.sentinel;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 定时任务类，包含流控功能
 */
@Component
public class ScheduledTask {

    /**
     * 定时执行的任务，使用Sentinel注解进行流控
     * 每5秒执行一次
     */
    @Scheduled(fixedRate = 100)
    @SentinelResource(value = "scheduledTask", blockHandler = "taskBlockHandler")
    public void executeTask() {
        System.out.println("执行定时任务...");
        // 模拟任务执行
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("定时任务执行完成");
    }

    /**
     * 定时任务流控处理方法
     * @param ex 阻塞异常
     */
    public void taskBlockHandler(BlockException ex) {
        System.out.println("定时任务流控触发！请稍后再试。");
    }

}
