package nl.espon.server.domain;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class EpsonLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String message;
    @Column(nullable = false, updatable = false)
    private Instant timestamp;

    protected EpsonLog() {}

    public EpsonLog(String message) {
        this.message = message;
        this.timestamp = Instant.now();
    }

    public long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
