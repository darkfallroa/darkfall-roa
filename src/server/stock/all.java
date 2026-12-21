// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class all
extends enm {
    public static final int aGs = 1;
    public static final int aGt = 2;
    public static final int aGu = 4;
    public static final int aGv = 8;
    public static final int aGw = 16;
    public static final int aGx = 32;
    public static final int aGy = 64;
    public static final int aGz = 128;
    public static final int aGA = 256;
    public static final int aGB = 512;
    public static final int aGC = 1024;
    public static final int aGD = 2048;
    public static final int aGE = 4096;
    public static final int aGF = 8192;
    public static final int aGG = 16384;
    public static final int aGH = 32768;
    public int aGI = 0;

    public all(int n2) {
        super(n2);
    }

    protected all() {
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof all) {
            all all2 = (all)object;
            int n2 = this.za();
            int n3 = all2.za();
            assert (n2 > 0);
            assert (n3 > 0);
            if (n2 == n3) {
                return 0;
            }
            if (n2 == 1) {
                return 1;
            }
            if (n2 == 2) {
                return 1;
            }
            if (n2 == 4) {
                return -1;
            }
            if (n2 == 8) {
                if (n3 == 1) {
                    return 1;
                }
                if (n3 == 4) {
                    return -1;
                }
            }
        }
        return super.compareTo(object);
    }

    public final int za() {
        if ((this.aGI & 4) > 0) {
            return 4;
        }
        if ((this.aGI & 1) > 0) {
            return 1;
        }
        if ((this.aGI & 2) > 0) {
            return 2;
        }
        if ((this.aGI & 8) > 0) {
            return 8;
        }
        dkh.c(5, "SFEventPropertyUpdate", "getMainEventType() Invalid EventType provided: " + this.aGI);
        assert (false);
        return -1;
    }

    @Override
    public Object dK() {
        return new Integer(this.aGI);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" EventType=");
        stringBuilder.append(this.aGI);
        stringBuilder.append(" MainEventType=");
        stringBuilder.append(this.za());
        return stringBuilder.toString();
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        all all2 = (all)enm2;
        all2.aGI = this.aGI;
    }
}

