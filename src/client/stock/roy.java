// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class roy {
    public static final int cpio = 0;
    public static final int cpip = 1;
    public static final int cpiq = 2;
    private static final String cpir = "v1";
    private final double cpis;
    private final double cpit;
    private int lrz = 0;
    private double cpiu;
    private long cpiv;
    private long cpiw;

    public roy(double d, double d2) {
        this.cpis = d > 0.0 ? d : 1.0;
        this.cpit = d2 > 0.0 ? d2 : 0.0;
    }

    public void aaa(long l, boolean bl) {
        if (this.cpiw == 0L) {
            this.cpiw = l;
            this.afk(l);
            return;
        }
        long l2 = l - this.cpiw;
        this.cpiw = l;
        if (l2 <= 0L) {
            return;
        }
        if (this.lrz == 0 && bl) {
            this.cpiu += (double)l2 / 1000.0;
            if (this.cpiu >= this.cpis) {
                long l3 = l - Math.round((this.cpiu - this.cpis) * 1000.0);
                this.cpiu = this.cpis;
                this.lrz = 1;
                this.cpiv = l3 + Math.round(this.cpit * 1000.0);
            }
        }
        this.afk(l);
    }

    private void afk(long l) {
        if (this.lrz == 1 && l >= this.cpiv) {
            this.lrz = 2;
        }
    }

    public boolean afl(long l) {
        if (this.lrz != 2) {
            return false;
        }
        this.lrz = 0;
        this.cpiu = 0.0;
        this.cpiv = 0L;
        this.cpiw = l;
        return true;
    }

    public int ele() {
        return this.lrz;
    }

    public boolean cqx() {
        return this.lrz == 2;
    }

    public double xjs() {
        return this.lrz == 0 ? Math.min(1.0, this.cpiu / this.cpis) : 1.0;
    }

    public long xjt() {
        return this.lrz == 0 ? 0L : this.cpiv;
    }

    public long afm(long l) {
        return this.lrz == 1 ? Math.max(0L, this.cpiv - l) : 0L;
    }

    public long afn(long l) {
        if (this.lrz == 2) {
            return 0L;
        }
        if (this.lrz == 1) {
            return (this.afm(l) + 999L) / 1000L;
        }
        return (long)Math.ceil(Math.max(0.0, this.cpis - this.cpiu) + this.cpit);
    }

    public String xju() {
        return "v1;fill=" + (long)Math.floor(this.cpiu) + ";timerEnd=" + this.xjt() + ";at=" + this.cpiw;
    }

    public static roy aab(String string, double d, double d2) {
        roy roy2 = new roy(d, d2);
        if (string == null) {
            return roy2;
        }
        String[] stringArray = string.split(";");
        if (stringArray.length != 4 || !cpir.equals(stringArray[0])) {
            return roy2;
        }
        try {
            long l = Long.parseLong(roy.afn(stringArray[1], "fill"));
            long l2 = Long.parseLong(roy.afn(stringArray[2], "timerEnd"));
            long l3 = Long.parseLong(roy.afn(stringArray[3], "at"));
            if (l < 0L || l2 < 0L || l3 < 0L) {
                return new roy(d, d2);
            }
            roy2.cpiw = l3;
            if (l2 > 0L) {
                roy2.lrz = 1;
                roy2.cpiu = roy2.cpis;
                roy2.cpiv = l2;
            } else {
                roy2.cpiu = Math.min((double)l, roy2.cpis);
            }
            return roy2;
        }
        catch (RuntimeException runtimeException) {
            return new roy(d, d2);
        }
    }

    private static String afn(String string, String string2) {
        if (!string.startsWith(string2 + "=")) {
            throw new IllegalArgumentException(string);
        }
        return string.substring(string2.length() + 1);
    }
}

