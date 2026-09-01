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
    private static final byte[] PARTIAL_CUT = new byte[]{0x1D, 0x56, 0x01};

    // Placement on paper
    private static final byte[] LEFT = new byte[]{0x1B, 0x61, 0x01};
    private static final byte[] CENTER = new byte[]{0x1B, 0x61, 0x01};
    private static final byte[] RIGHT = new byte[]{0x1B, 0x61, 0x02};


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

    public void printQrCode(String data) throws PrinterUnavailableException {
        try (Socket socket = new Socket(ip, port)) {
            OutputStream out = socket.getOutputStream();

            out.write(INITIALIZE);

            out.write(CENTER);
            // 1. module size = 6
            out.write(new byte[]{0x1D, 0x28, 0x6B, 0x03, 0x00, 0x31, 0x43, 0x06});

            out.write(new byte[]{0x1D, 0x28, 0x6B, 0x03, 0x00, 0x31, 0x45, 0x32});

            // 3. store the data
            byte[] bytes = data.getBytes(CHARSET);
            int len = bytes.length + 3;
            out.write(new byte[]{
                    0x1D, 0x28, 0x6B,
                    (byte) (len & 0xFF), (byte) ((len >> 8) & 0xFF),
                    0x31, 0x50, 0x30
            });
            out.write(bytes);

            out.write(new byte[]{0x1D, 0x28, 0x6B, 0x03, 0x00, 0x31, 0x51, 0x30});

            out.write(FEED);
            out.write(CUT);
            out.flush();
        } catch (IOException ex) {
            throw new PrinterUnavailableException("Printer unreachable");
        }
    }
}
