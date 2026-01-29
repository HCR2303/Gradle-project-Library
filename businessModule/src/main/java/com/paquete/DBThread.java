package com.paquete;

import java.util.function.Supplier;

public class DBThread<T> extends Thread {
    private final Object monitor;
    private final Supplier<T> task; // Usamos Supplier en vez de Runnable para poder devolver cosas
    private T result;               // Aquí guardaremos lo que devuelva la DB
    private boolean success = false;

    // Constructor privado, solo lo usamos internamente
    private DBThread(Object monitor, Supplier<T> task) {
        this.monitor = monitor;
        this.task = task;
    }

    @Override
    public void run() {
        try {
            this.result = task.get();
            this.success = true;
        } catch (Exception e) {
            e.printStackTrace();
            this.success = false;
        }

        synchronized (monitor) {
            monitor.notify();
        }
    }


    public static <T> T executeQuery(Object monitor, Supplier<T> task) {
        DBThread<T> hilo = new DBThread<>(monitor, task);
        hilo.start();

        esperar(monitor);

        return hilo.success ? hilo.result : null;
    }


    public static boolean executeAction(Object monitor, Runnable task) {

        DBThread<Object> hilo = new DBThread<>(monitor, () -> {
            task.run();
            return null;
        });
        hilo.start();

        esperar(monitor);

        return hilo.success;
    }


    private static void esperar(Object monitor) {
        synchronized (monitor) {
            try {
                monitor.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
