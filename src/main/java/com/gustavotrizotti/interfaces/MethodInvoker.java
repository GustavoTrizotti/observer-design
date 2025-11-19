package com.gustavotrizotti.interfaces;

@FunctionalInterface
public interface MethodInvoker {
    Object invoke(Object... args) throws Exception;
}