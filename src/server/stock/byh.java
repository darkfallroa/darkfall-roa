// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.List;

public class byh
extends Thread {
    public static final int doT = 0x400000;
    public static final int doU = 0x400000;
    private DatagramSocket doV = null;
    private boolean doW = false;
    private String Te = this.getClassName();
    private int doX = 0;
    private int doY = 0;
    private boolean doZ = true;
    private int dpa = 0;
    protected List dpb = null;

    public byh(int n2, int n3) {
        this.doW = true;
        this.doX = n2;
        this.doY = n3;
    }

    public byh(int n2) {
        this.doW = false;
        this.dpa = n2;
        this.dpb = kvs.cgy();
    }

    protected final void debug(String string) {
        this.n(0, string);
    }

    protected final void n(int n2, String string) {
        dkh.c(n2, this.Te, string);
    }

    private String getClassName() {
        String string = this.getClass().getName();
        string = string.substring(string.lastIndexOf(46) + 1, string.length());
        return string;
    }

    public final void bind() {
        assert (this.doW);
        try {
            this.doV = new DatagramSocket(this.doX);
            this.doV.setSendBufferSize(0x400000);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void close() {
        try {
            this.doV.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void eM(String string) {
        assert (this.doW);
        byte[] byArray = string.getBytes();
        this.a(byArray);
    }

    protected final void a(byte[] byArray) {
        assert (this.doW);
        try {
            DatagramPacket datagramPacket = new DatagramPacket(byArray, byArray.length, InetAddress.getLocalHost(), this.doY);
            this.doV.send(datagramPacket);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public final void run() {
        assert (!this.doW);
        this.kw(this.dpa);
    }

    private void kw(int n2) {
        assert (!this.doW);
        try {
            DatagramSocket datagramSocket = new DatagramSocket(n2);
            datagramSocket.setSoTimeout(100);
            datagramSocket.setReceiveBufferSize(0x400000);
            DatagramPacket datagramPacket = new DatagramPacket(new byte[2000], 2000);
            while (this.doZ) {
                try {
                    datagramSocket.receive(datagramPacket);
                    this.a(datagramPacket);
                }
                catch (Exception exception) {}
            }
            datagramSocket.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void stopListening() {
        assert (!this.doW);
        this.doZ = false;
    }

    private void a(DatagramPacket datagramPacket) {
        byte[] byArray = datagramPacket.getData();
        if (byArray == null || byArray.length == 0) {
            return;
        }
        String string = new String(byArray, 0, byArray.length);
        this.eb(string);
    }

    protected void eb(String string) {
        this.dpb.add(string);
    }
}

