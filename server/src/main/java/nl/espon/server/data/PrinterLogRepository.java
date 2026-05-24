package nl.espon.server.data;

import nl.espon.server.domain.PrinterLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrinterLogRepository extends JpaRepository<PrinterLog, Long> {
}
