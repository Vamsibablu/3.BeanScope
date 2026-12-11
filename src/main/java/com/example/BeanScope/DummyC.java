package com.example.BeanScope;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class DummyC {
    DummyC(){
        System.out.println("dummyC constrcutor");
    }
    public void dummyCMethod(){
        System.out.println("dummyC method");
    }
}
