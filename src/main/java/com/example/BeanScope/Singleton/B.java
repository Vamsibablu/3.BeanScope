package com.example.BeanScope.Singleton;

import com.example.BeanScope.OrderServiceSingleton;
import org.springframework.stereotype.Component;

@Component
public class B {
    private final OrderServiceSingleton orderServiceSingleton;

    B(OrderServiceSingleton orderServiceSingleton){
        this.orderServiceSingleton = orderServiceSingleton;
    }

    public void getCounter(){
        System.out.println("printing counter in Class B "+orderServiceSingleton.counter);
    }

}
