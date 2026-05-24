package nl.espon.server.application;

import jakarta.transaction.Transactional;
import nl.espon.server.data.EpsonLogRepository;
import nl.espon.server.domain.EpsonLog;
import nl.espon.server.presentation.dto.PrintRequest;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class EpsonLogService {
    private final EpsonLogRepository epsonLogRepository;
    private final PrinterService printerService;

    public EpsonLogService(EpsonLogRepository epsonLogRepository, PrinterService printerService) {
        this.epsonLogRepository = epsonLogRepository;
        this.printerService = printerService;
    }

    public void print(PrintRequest printRequest) {
        this.printerService.print(printRequest.message());

        EpsonLog epsonLog = new EpsonLog(printRequest.message());

        this.epsonLogRepository.save(epsonLog);
    }
}
