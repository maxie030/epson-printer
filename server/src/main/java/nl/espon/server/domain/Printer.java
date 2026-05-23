package nl.espon.server.domain;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class Printer {
    private final static byte[] INITIALIZE = new byte[]{0x1B, 0x40};
    private final static byte[] FEED = new byte[]{0x0A, 0x0A, 0x0A, 0x0A, 0x0A,  0x0A, 0x0A, 0x0A, 0x0A};
    private final static byte[] CUT = new byte[]{0x1D, 0x56, 0x00};

    private final Socket socket;

    public Printer(String ip, int port) throws IOException {
        this.socket = new Socket(ip, port);
    }

    public void print(String message) {
        try {
            final OutputStream out = this.socket.getOutputStream();

            out.write(INITIALIZE);

            out.write(message.getBytes());

            out.write(FEED);

            out.write(CUT);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
