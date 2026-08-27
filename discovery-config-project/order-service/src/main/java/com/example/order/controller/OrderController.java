package com.example.order.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope // 런타임에 외부 설정을 주입받아 빈(Bean)을 재생성하는 주기 명시
public class OrderController {

  // 외부 Config 서버로부터 주입받을 메시지
  @Value("${order.status.message:기본메시지}")
  private String message;

  @GetMapping("/message")
  public String getMessage() {
    return message;
  }
}