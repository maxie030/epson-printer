package nl.espon.server.data;

import nl.espon.server.domain.EpsonLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpsonLogRepository extends JpaRepository<EpsonLog, Long> {
}
