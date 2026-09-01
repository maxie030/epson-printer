package nl.espon.server.application;

import nl.espon.server.domain.Printer;
import nl.espon.server.presentation.dto.PrintRequest;
import org.springframework.stereotype.Service;

@Service
public class PrinterService {
    private final Printer printer;
    private final PrinterLogService printerLogService;

    public PrinterService(Printer printer, PrinterLogService printerLogService) {
        this.printer = printer;
        this.printerLogService = printerLogService;
    }

    public void print(PrintRequest printRequest, String ipAddress) {
        this.printer.print(printRequest.message());
//        this.printer.printQrCode(printRequest.message());

        this.printerLogService.logMessage(printRequest.message(), ipAddress);
    }

}
