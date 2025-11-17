package org.example;

import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocolFactory;
import org.apache.thrift.server.TServer;
import org.apache.thrift.server.TSimpleServer;
// Você também pode usar TThreadPoolServer para produção
import org.apache.thrift.transport.TServerSocket;
import org.apache.thrift.transport.TServerTransport;
import org.example.Greeter;

public class Server {
    public static void main(String[] args) throws Exception {
        GreeterHandler handler = new GreeterHandler();
        Greeter.Processor<GreeterHandler> processor = new Greeter.Processor<>(handler);
        TServerTransport serverTransport = new TServerSocket(9090);
        TProtocolFactory protocolFactory = new TBinaryProtocol.Factory();
        TServer server = new TSimpleServer(
                new TServer.Args(serverTransport)
                        .processor(processor)
                        .protocolFactory(protocolFactory)
        );
        System.out.println("Servidor Thrift escutando na porta 9090...");
        server.serve();
    }
}