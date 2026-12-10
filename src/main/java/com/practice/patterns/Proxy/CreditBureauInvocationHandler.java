package com.practice.patterns.Proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class CreditBureauInvocationHandler implements InvocationHandler {

    private final Object target;

    public CreditBureauInvocationHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("Checking user authorization...");

        boolean authorized = true;

        if (!authorized) {
            System.out.println("Access denied!");
            return null;
        }

        System.out.println("Authorization successful.");

        return method.invoke(target, args);
    }
}
