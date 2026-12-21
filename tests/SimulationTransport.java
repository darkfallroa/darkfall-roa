package dfhost.net;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
public final class SimulationTransport {
    public static final class SimClient {
        public final Socket s;
        public final InputStream in;
        public final OutputStream out;
        public final RecordCodec codec = RecordCodec.permissive();
        public final RecordCodec.StreamDecoder dec = codec.newDecoder();
        public final Mangler.Send send = new Mangler.Send();
        public final Mangler.Recv recv = new Mangler.Recv();
        public final LinkedList<Record> inbox = new LinkedList<Record>();
        int pingId;
        public SimClient(int port) throws IOException {
            if(port<49430||port>49700)throw new IllegalArgumentException();
            s = new Socket(java.net.InetAddress.getByAddress(new byte[]{127,0,0,1}),port);
            s.setTcpNoDelay(true);
            s.setSoTimeout(100);
            in = s.getInputStream();
            out = s.getOutputStream();
        }
        public void send(Record r) throws IOException {
            for (byte[] b : codec.encodeBatches(Collections.singletonList(r))) {
                out.write(send.mangle(b));
            }
            out.flush();
        }
        public Record next(long timeoutMs) throws IOException {
            long end = System.currentTimeMillis() + timeoutMs;
            byte[] buf = new byte[4096];
            while (inbox.isEmpty()) {
                if (System.currentTimeMillis() > end) {
                    return null;
                }
                int n;
                try {
                    n = in.read(buf);
                } catch (SocketTimeoutException e) {
                    continue;
                }
                if (n < 0) {
                    throw new EOFException("server closed");
                }
                byte[] p = recv.mangle(buf, 0, n);
                dec.feed(p, 0, p.length);
                Record r;
                while ((r = dec.next()) != null) {
                    inbox.add(r);
                }
            }
            return inbox.removeFirst();
        }
        public Record expect(int type, long timeoutMs, List<Record> skipped) throws IOException {
            long end = System.currentTimeMillis() + timeoutMs;
            while (true) {
                Record r = next(Math.max(1, end - System.currentTimeMillis()));
                if (r == null) {
                    return null;
                }
                if (r.type == type) {
                    return r;
                }
                if (skipped != null) {
                    skipped.add(r);
                }
            }
        }
        public void close() throws IOException {
            s.close();
        }
    }
}
