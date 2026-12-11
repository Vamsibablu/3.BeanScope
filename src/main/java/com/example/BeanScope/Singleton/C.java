package com.example.BeanScope.Singleton;

import com.example.BeanScope.DummyC;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class C {
    private final DummyC dummyC;
    C(@Lazy DummyC dummyC){
        this.dummyC = dummyC;
        System.out.println("C Constructor");
    }

    @PostConstruct
    void  init(){
        System.out.println("c post construct");
    }

    public void callDummyCFromC(){
        // DummyC object starts getting created here because of lazy annotation at constructor injection
        dummyC.dummyCMethod();
    }
}
