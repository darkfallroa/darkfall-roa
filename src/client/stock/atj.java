// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class atj
extends asq {
    public static final int goj = 1;
    public static final int gok = 2;
    public static final int gol = 4;
    public static final int gom = 8;
    public static final int gon = 16;
    public static final int goo = 32;
    public static final int gop = 64;
    public static final int goq = 128;
    public static final int gor = 256;
    public static final int gos = 512;
    public static final int got = 1024;
    public static final int gou = 2048;
    public static final int gov = 4096;
    public static final int gow = 8192;
    public static final int gox = 16384;
    public static final int goy = 32768;
    public int goz = 0;

    public atj(int n) {
        super(n);
    }

    protected atj() {
    }

    @Override
    protected int wmk() {
        if ((this.goz & 4) > 0) {
            return 1;
        }
        if ((this.goz & 3) > 0) {
            return 2;
        }
        if ((this.goz & 8) > 0) {
            return 3;
        }
        return 4;
    }

    public final int bzn() {
        if ((this.goz & 4) > 0) {
            return 4;
        }
        if ((this.goz & 1) > 0) {
            return 1;
        }
        if ((this.goz & 2) > 0) {
            return 2;
        }
        if ((this.goz & 8) > 0) {
            return 8;
        }
        nhv.aav(5, "SFEventPropertyUpdate", "getMainEventType() Invalid EventType provided: " + this.goz);
        assert (false);
        return -1;
    }

    @Override
    public Object bzj() {
        return new Integer(this.goz);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" EventType=");
        stringBuilder.append(this.goz);
        stringBuilder.append(" MainEventType=");
        stringBuilder.append(this.bzn());
        return stringBuilder.toString();
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atj atj2 = (atj)asq2;
        atj2.goz = this.goz;
    }
}

