// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.List;

public class nhf
extends Thread {
    public static final int bthv = 0x400000;
    public static final int bthw = 0x400000;
    private DatagramSocket bthx = null;
    private boolean bthy = false;
    private String aaob = this.acj();
    private int bthz = 0;
    private int bnwe = 0;
    private boolean btia = true;
    private int btib = 0;
    protected List btic = null;

    public nhf(int n, int n2) {
        this.bthy = true;
        this.bthz = n;
        this.bnwe = n2;
    }

    public nhf(int n) {
        this.bthy = false;
        this.btib = n;
        this.btic = ner.rzj();
    }

    protected final void brg(String string) {
        this.acb(0, string);
    }

    protected final void acb(int n, String string) {
        nhv.aav(n, this.aaob, string);
    }

    private String acj() {
        String string = this.getClass().getName();
        string = string.substring(string.lastIndexOf(46) + 1, string.length());
        return string;
    }

    public final void sgp() {
        assert (this.bthy);
        try {
            this.bthx = new DatagramSocket(this.bthz);
            this.bthx.setSendBufferSize(0x400000);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void close() {
        try {
            this.bthx.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void brh(String string) {
        assert (this.bthy);
        byte[] byArray = string.getBytes();
        this.aab(byArray);
    }

    protected final void aab(byte[] byArray) {
        assert (this.bthy);
        try {
            DatagramPacket datagramPacket = new DatagramPacket(byArray, byArray.length, InetAddress.getLocalHost(), this.bnwe);
            this.bthx.send(datagramPacket);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public final void run() {
        assert (!this.bthy);
        this.dxl(this.btib);
    }

    private void dxl(int n) {
        assert (!this.bthy);
        try {
            DatagramSocket datagramSocket = new DatagramSocket(n);
            datagramSocket.setSoTimeout(100);
            datagramSocket.setReceiveBufferSize(0x400000);
            DatagramPacket datagramPacket = new DatagramPacket(new byte[2000], 2000);
            while (this.btia) {
                try {
                    datagramSocket.receive(datagramPacket);
                    this.aaa(datagramPacket);
                }
                catch (Exception exception) {}
            }
            datagramSocket.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void sgr() {
        assert (!this.bthy);
        this.btia = false;
    }

    private void aaa(DatagramPacket datagramPacket) {
        byte[] byArray = datagramPacket.getData();
        if (byArray == null || byArray.length == 0) {
            return;
        }
        String string = new String(byArray, 0, byArray.length);
        this.bnw(string);
    }

    protected void bnw(String string) {
        this.btic.add(string);
    }
}

