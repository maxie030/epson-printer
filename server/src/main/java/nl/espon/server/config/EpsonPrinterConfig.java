package nl.espon.server.config;

import nl.espon.server.domain.Printer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class EpsonPrinterConfig {

    @Bean
    public Printer getPrinterService(@Value("${epson-ip}") String ip, @Value("${epson-port}") int port) {
        return new Printer(ip, port);
    }
}
