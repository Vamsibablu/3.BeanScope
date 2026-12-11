package com.example.BeanScope.Singleton;

import com.example.BeanScope.OrderServiceSingleton;
import org.springframework.stereotype.Component;

@Component
public class A {
    private final OrderServiceSingleton orderServiceSingleton;

    A(OrderServiceSingleton orderServiceSingleton){
        this.orderServiceSingleton = orderServiceSingleton;
    }

    public void IncrementCounter(){
        orderServiceSingleton.counter++;
    }
}
