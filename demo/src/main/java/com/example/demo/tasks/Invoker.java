package com.example.demo.tasks;

import java.util.concurrent.Executor;

public class Invoker implements Executor {

    @Override
    public void execute(Runnable impl) {
        impl.run();

    }
}
