package nl.espon.server.application;

import jakarta.transaction.Transactional;
import nl.espon.server.data.PrinterLogRepository;
import nl.espon.server.domain.PrinterLog;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class PrinterLogService {
    private final PrinterLogRepository printerLogRepository;

    public PrinterLogService(PrinterLogRepository printerLogRepository) {
        this.printerLogRepository = printerLogRepository;
    }

    protected void logMessage(String message, String ipAddress) {
        PrinterLog epsonLog = new PrinterLog(message,  ipAddress);

        this.printerLogRepository.save(epsonLog);
    }
}
