package nl.espon.server.config;

import nl.espon.server.domain.Printer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
public class EpsonPrinterConfig {
    @Value("${epson-ip}")
    private String ip;
    @Value("${epson-port}")
    private int port;

    @Bean
    public Printer getPrinterService() {
        try {
            return new Printer(ip, port);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
