package com.example.BeanScope;

import com.example.BeanScope.Singleton.A;
import com.example.BeanScope.Singleton.B;
import com.example.BeanScope.Singleton.C;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class BeanScopeApplication {

	public static void main(String[] args) {
//		SpringApplication.run(BeanScopeApplication.class, args);
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        A a = context.getBean(A.class);
        a.IncrementCounter();

        B b = context.getBean(B.class);
        b.getCounter();

        // lazy annotation at component as well as at constructor argument
        // the below is used for circular reference in constructor injection
        C c = context.getBean(C.class);
        c.callDummyCFromC();
	}

}
