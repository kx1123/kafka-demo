/*
 * Copyright 2013-2018 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.jkx.kafkademo.demos.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * @author <a href="mailto:chenxilzx1@gmail.com">theonefx</a>
 */
@RestController
public class BasicController {
    // ==========================================
    // 1. 生产者 (Producer) 代码
    // ==========================================
    // Spring Boot 自动装配的 Kafka 发送模板，直接拿来用
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    // 写一个 HTTP 接口，当访问这个接口时，就往 Kafka 发一条消息
    @GetMapping("/send")
    public String sendMessage(@RequestParam("msg") String msg) {
        // 参数 1: Topic 名称 (我们刚才用命令建好的那个)
        // 参数 2: 具体要发送的消息内容
        kafkaTemplate.send("hello-kafka", msg);
        return "✅ 消息已成功发送到 Kafka: " + msg;
    }


    // ==========================================
    // 2. 消费者 (Consumer) 代码
    // ==========================================
    // @KafkaListener 是灵魂！只要加上它，Spring Boot 就会在后台死循环拉取数据
    @KafkaListener(topics = "hello-kafka", groupId = "my-java-group")
    public void listen(String message) {
        System.out.println("📦 Java消费者收到快递啦: " + message);
    }
}
