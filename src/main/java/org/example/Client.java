package org.example;

import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.TSocket;
import org.apache.thrift.transport.TTransport;
import org.example.Greeter;

public class Client {
    public static void main(String[] args) throws Exception {
        String name = args.length > 0 ? args[0] : "Mundo";
        TTransport transport = new TSocket("127.0.0.1", 9090);
        transport.open();
        TProtocol protocol = new TBinaryProtocol(transport);
        Greeter.Client client = new Greeter.Client(protocol);
        String resposta = client.sayHello(name);
        System.out.println("Resposta do servidor: " + resposta);
        transport.close();
    }
}