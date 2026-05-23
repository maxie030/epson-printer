package nl.espon.server.application;

import nl.espon.server.domain.Printer;
import org.springframework.stereotype.Service;

@Service
public class PrinterService {
    private final Printer printer;

    public PrinterService(Printer printer) {
        this.printer = printer;
    }

    public void print(String message) {
        printer.print(message);
    }

}
