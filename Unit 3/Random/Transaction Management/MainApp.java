package com.example.bank;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        BankingService service = ctx.getBean(BankingService.class);
        service.transferMoney(1, 2, 500);
        System.out.println("Transfer Successful");
        ctx.close();
    }
}
