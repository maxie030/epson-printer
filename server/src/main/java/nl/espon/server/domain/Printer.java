package nl.espon.server.domain;

import nl.espon.server.exception.exception.PrinterUnavailableException;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;

public class Printer {
    private static final byte[] INITIALIZE = new byte[]{0x1B, 0x40};
    private static final byte[] FEED = new byte[]{0x1B, 0x64, 0x07};
    private static final byte[] CUT = new byte[]{0x1D, 0x56, 0x00};
    private static final Charset CHARSET = Charset.forName("CP850");

    private final String ip;
    private final int port;

    public Printer(String ip, int port) {
        this.ip = ip;
        this.port = port;
    }

    public void print(String message) throws PrinterUnavailableException {
        try (Socket socket = new Socket(ip, port)){
            final OutputStream out = socket.getOutputStream();

            out.write(INITIALIZE);

            out.write(message.getBytes(CHARSET));

            out.write(FEED);

            out.write(CUT);

        } catch (IOException ex) {
            throw new PrinterUnavailableException("Printer unavailable");
        }
    }
}
