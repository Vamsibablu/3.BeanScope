package com.example.BeanScope;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
@Lazy
public class OrderServiceSingleton {
    public int counter = 0;
    OrderServiceSingleton(){
        System.out.println("Order Service Constructor");
    }
}
