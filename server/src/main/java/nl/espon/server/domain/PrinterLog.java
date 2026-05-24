package nl.espon.server.domain;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class PrinterLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String message;
    @Column(updatable = false)
    private String ipAddress;
    @Column(nullable = false, updatable = false)
    private Instant timestamp;

    protected PrinterLog() {}

    public PrinterLog(String message,  String ipAddress) {
        this.message = message;
        this.ipAddress = ipAddress;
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

    public String getIpAddress() {
        return ipAddress;
    }
}
