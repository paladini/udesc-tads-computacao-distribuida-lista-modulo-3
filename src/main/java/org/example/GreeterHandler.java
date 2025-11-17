package org.example;

public class GreeterHandler implements org.example.Greeter.Iface {
    @Override
    public String sayHello(String name) {
        if (name == null || name.isBlank()) {
            name = "Mundo";
        }
        return "Olá, " + name + "!";
    }
}
