package br.ufrn.dimap;

import br.ufrn.dimap.hosting.AlienAppBuilder;
import br.ufrn.dimap.service_discovery.hosting.ServiceDiscoveryServerModule;
import br.ufrn.dimap.transport.UdpBeamProtocol;

public class Main {
    public static void main(String[] args) {
        var appBuilder = new AlienAppBuilder(Main.class);

        appBuilder.addModule(new ServiceDiscoveryServerModule());
        appBuilder.useProtocol(UdpBeamProtocol.getFactory());

        var app = appBuilder.build();
        String port = appBuilder.getConfiguration().tryGet("PORT").orElse("5000");
        System.out.println("ServiceDiscovery (UDP) rodando na porta " + port + "...");
        app.start();
    }
}
