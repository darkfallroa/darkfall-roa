// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.awt.Color;
import java.text.DecimalFormat;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public final class SFColorRGBA
implements Comparable,
ndu,
IPersistable {
    private static final nhy Out = nhy.btjl;
    public static final SFColorRGBA BRIGHT_WHITE = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    public static final SFColorRGBA BRIGHT_WHITE_TRANSPARENT = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f);
    public static final SFColorRGBA BLACK = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
    public static final SFColorRGBA BLACK_TRANSPARENT = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
    public static final SFColorRGBA COLORSHIFT_NEUTRAL = BRIGHT_WHITE;
    public static final IPersistor Persistor = new nes();
    public final float a;
    public final float r;
    public final float g;
    public final float b;
    public long ccode = -1L;

    public static SFColorRGBA fromString(String string) {
        if (string.charAt(0) != '[') {
            return null;
        }
        int n = string.length() - 1;
        if (string.charAt(n) != ']') {
            return null;
        }
        String string2 = string.substring(1, n);
        return SFColorRGBA.parseColorRGBA(string2);
    }

    public static SFColorRGBA parseColorRGBA(String string) {
        int n;
        if (string.startsWith("[")) {
            string = string.substring(1);
        }
        if (string.endsWith("]")) {
            string = string.substring(0, string.length() - 1);
        }
        if ((n = string.indexOf(44)) == -1) {
            throw new NumberFormatException("expected comma");
        }
        int n2 = string.indexOf(44, n + 1);
        if (n2 == -1) {
            throw new NumberFormatException("expected comma");
        }
        int n3 = string.indexOf(44, n2 + 1);
        if (n3 == -1) {
            throw new NumberFormatException("expected comma");
        }
        String string2 = string.substring(0, n);
        float f = Float.parseFloat(string2.trim());
        string2 = string.substring(n + 1, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        string2 = string.substring(n3 + 1);
        float f4 = Float.parseFloat(string2.trim());
        return new SFColorRGBA(f, f2, f3, f4, true);
    }

    public static SFColorRGBA parseColorRGBA_NoException(String string) {
        int n = string.indexOf(44);
        if (n == -1) {
            nhv.aav(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        int n2 = string.indexOf(44, n + 1);
        if (n2 == -1) {
            nhv.aav(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        int n3 = string.indexOf(44, n2 + 1);
        if (n3 == -1) {
            nhv.aav(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        String string2 = string.substring(0, n);
        float f = Float.parseFloat(string2.trim());
        string2 = string.substring(n + 1, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        string2 = string.substring(n3 + 1);
        float f4 = Float.parseFloat(string2.trim());
        return new SFColorRGBA(f, f2, f3, f4, true);
    }

    public static SFColorRGBA parseColorRGB_NoException(String string) {
        int n = string.indexOf(44);
        if (n == -1) {
            nhv.aav(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        int n2 = string.indexOf(44, n + 1);
        if (n2 == -1) {
            nhv.aav(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        String string2 = string.substring(0, n);
        float f = Float.parseFloat(string2.trim());
        string2 = string.substring(n + 1, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1);
        float f3 = Float.parseFloat(string2.trim());
        float f4 = 1.0f;
        return new SFColorRGBA(f, f2, f3, f4, true);
    }

    public static SFColorRGBA randomColorFromMinMax(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        if (sFColorRGBA == null || sFColorRGBA2 == null) {
            assert (false);
            return new SFColorRGBA();
        }
        float f = sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * (float)Math.random();
        float f2 = sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * (float)Math.random();
        float f3 = sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * (float)Math.random();
        float f4 = sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * (float)Math.random();
        return new SFColorRGBA(f, f2, f3, f4);
    }

    public static long getIntegerCode(float f, float f2, float f3, float f4) {
        long l = Math.round(f * 255.0f);
        l <<= 24;
        l += (long)(Math.round(f2 * 255.0f) << 16);
        l += (long)(Math.round(f3 * 255.0f) << 8);
        return l += (long)Math.round(f4 * 255.0f);
    }

    public static long getIntegerCode(int n, int n2, int n3, int n4) {
        long l = n & 0xFF;
        l <<= 24;
        l += (long)((n2 & 0xFF) << 16);
        l += (long)((n4 & 0xFF) << 8);
        return l += (long)(n2 & 0xFF);
    }

    public SFColorRGBA(float f, float f2, float f3, float f4) {
        assert (f4 >= 0.0f && f4 <= 1.0f) : f4;
        assert (f >= 0.0f && f <= 1.0f) : f;
        assert (f2 >= 0.0f && f2 <= 1.0f) : f2;
        assert (f3 >= 0.0f && f3 <= 1.0f) : f3;
        this.a = f4;
        this.r = f;
        this.g = f2;
        this.b = f3;
        this.ccode = SFColorRGBA.getIntegerCode(this.r, this.g, this.b, this.a);
    }

    public Color getColor() {
        return new Color(this.r, this.g, this.b, this.a);
    }

    public nmh getVector4() {
        return new nmh(this.a, this.r, this.g, this.b);
    }

    public SFColorRGBA(float f, float f2, float f3, float f4, boolean bl) {
        assert (bl);
        this.a = f4;
        this.r = f;
        this.g = f2;
        this.b = f3;
        this.ccode = SFColorRGBA.getIntegerCode(this.r, this.g, this.b, this.a);
    }

    public SFColorRGBA(SFColorRGBA sFColorRGBA) {
        this.r = sFColorRGBA.r;
        this.g = sFColorRGBA.g;
        this.b = sFColorRGBA.b;
        this.a = sFColorRGBA.a;
        this.ccode = SFColorRGBA.getIntegerCode(this.r, this.g, this.b, this.a);
    }

    public SFColorRGBA(Color color) {
        this.r = (float)color.getRed() / 255.0f;
        this.g = (float)color.getGreen() / 255.0f;
        this.b = (float)color.getBlue() / 255.0f;
        this.a = 1.0f;
        this.ccode = SFColorRGBA.getIntegerCode(this.r, this.g, this.b, this.a);
    }

    public SFColorRGBA(ncy ncy2) {
        this.r = ncy2.boob;
        this.g = ncy2.ifl;
        this.b = ncy2.booc;
        this.a = ncy2.bood;
        this.ccode = SFColorRGBA.getIntegerCode(this.r, this.g, this.b, this.a);
    }

    public SFColorRGBA(float f, float f2, float f3) {
        this(f, f2, f3, 1.0f);
    }

    public SFColorRGBA(int n, int n2, int n3, int n4) {
        this((float)n / 255.0f, (float)n2 / 255.0f, (float)n3 / 255.0f, (float)n4 / 255.0f);
    }

    public final SFColorRGBA newShiftedBy(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(COLORSHIFT_NEUTRAL)) {
            return this;
        }
        return new SFColorRGBA(this.r * sFColorRGBA.r, this.g * sFColorRGBA.g, this.b * sFColorRGBA.b, this.a * sFColorRGBA.a, true);
    }

    public final SFColorRGBA newShiftedRGB(float f) {
        return new SFColorRGBA(this.r * f, this.g * f, this.b * f, this.a, true);
    }

    public final SFColorRGBA newColorshiftFor(SFColorRGBA sFColorRGBA) {
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(sFColorRGBA.r / this.r, sFColorRGBA.g / this.g, sFColorRGBA.b / this.b, sFColorRGBA.a / this.a, true);
        assert (this.newShiftedBy(sFColorRGBA2).equals(sFColorRGBA));
        return sFColorRGBA2;
    }

    public static final SFColorRGBA newAverage(SFColorRGBA[] sFColorRGBAArray) {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i = 0; i < sFColorRGBAArray.length; ++i) {
            f += sFColorRGBAArray[i].r;
            f2 += sFColorRGBAArray[i].g;
            f3 += sFColorRGBAArray[i].b;
            f4 += sFColorRGBAArray[i].a;
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(f /= (float)sFColorRGBAArray.length, f2 /= (float)sFColorRGBAArray.length, f3 /= (float)sFColorRGBAArray.length, f4 /= (float)sFColorRGBAArray.length, true);
        sFColorRGBA = sFColorRGBA.newValid();
        return sFColorRGBA;
    }

    public final boolean equals(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA == this) {
            return true;
        }
        return this.equals(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
    }

    public final boolean equals(float f, float f2, float f3, float f4) {
        return nfu.abs(this.r, f) && nfu.abs(this.g, f2) && nfu.abs(this.b, f3) && nfu.abs(this.a, f4);
    }

    public final boolean equals(Object object) {
        if (object instanceof SFColorRGBA) {
            return this.equals((SFColorRGBA)object);
        }
        assert (false);
        return false;
    }

    public static boolean equals(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        if (sFColorRGBA == null && sFColorRGBA2 == null) {
            return true;
        }
        if (sFColorRGBA == null) {
            return false;
        }
        if (sFColorRGBA2 == null) {
            return false;
        }
        return sFColorRGBA.equals(sFColorRGBA2);
    }

    public final SFColorRGBA newValid() {
        float f = this.r;
        float f2 = this.g;
        float f3 = this.b;
        float f4 = this.a;
        boolean bl = false;
        if (f < 0.0f) {
            f = 0.0f;
            bl = true;
        } else if (f > 1.0f) {
            f = 1.0f;
            bl = true;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
            bl = true;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
            bl = true;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
            bl = true;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
            bl = true;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
            bl = true;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
            bl = true;
        }
        if (!bl) {
            return this;
        }
        return new SFColorRGBA(f, f2, f3, f4);
    }

    public final String toStringSimple() {
        return this.r + "," + this.g + "," + this.b + "," + this.a;
    }

    public final String toString() {
        DecimalFormat decimalFormat = nfe.bqt("#0.00");
        return "[" + decimalFormat.format(this.r) + ", " + decimalFormat.format(this.g) + ", " + decimalFormat.format(this.b) + ", " + decimalFormat.format(this.a) + "]";
    }

    public static SFColorRGBA newLerp(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, float f) {
        float f2 = sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * f;
        float f3 = sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * f;
        float f4 = sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * f;
        float f5 = sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * f;
        return new SFColorRGBA(f2, f3, f4, f5, true);
    }

    public static void lerpFrom(ncy ncy2, ncy ncy3, float f) {
        ncy2.boob += (ncy3.boob - ncy2.boob) * f;
        ncy2.ifl += (ncy3.ifl - ncy2.ifl) * f;
        ncy2.booc += (ncy3.booc - ncy2.booc) * f;
        ncy2.bood += (ncy3.bood - ncy2.bood) * f;
    }

    public static void lerpTo(ncy ncy2, ncy ncy3, float f) {
        ncy3.boob = ncy2.boob + (ncy3.boob - ncy2.boob) * f;
        ncy3.ifl = ncy2.ifl + (ncy3.ifl - ncy2.ifl) * f;
        ncy3.booc = ncy2.booc + (ncy3.booc - ncy2.booc) * f;
        ncy3.bood = ncy2.bood + (ncy3.bood - ncy2.bood) * f;
    }

    public static boolean isAGreaterThanB(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        return (sFColorRGBA.r + sFColorRGBA.g + sFColorRGBA.b + sFColorRGBA.a) / 4.0f >= (sFColorRGBA2.r + sFColorRGBA2.g + sFColorRGBA2.b + sFColorRGBA2.a) / 4.0f;
    }

    public static boolean isAGreaterThanB(ncy ncy2, ncy ncy3) {
        return (ncy2.boob + ncy2.ifl + ncy2.booc + ncy2.bood) / 4.0f >= (ncy3.boob + ncy3.ifl + ncy3.booc + ncy3.bood) / 4.0f;
    }

    public float distance(SFColorRGBA sFColorRGBA) {
        double d = this.r - sFColorRGBA.r;
        double d2 = this.g - sFColorRGBA.g;
        double d3 = this.b - sFColorRGBA.b;
        double d4 = this.a - sFColorRGBA.a;
        double d5 = d * d + d2 * d2 + d3 * d3 + d4 * d4;
        d5 = Math.sqrt(d5);
        return (float)d5;
    }

    public long getIntegerCode() {
        return this.ccode;
    }

    public String getHexString() {
        long l = this.getIntegerCode();
        Object object = Long.toHexString(l);
        while (((String)object).length() < 8) {
            object = "0" + (String)object;
        }
        return object;
    }

    public IPersistable persistablePersist(SFPersistence sFPersistence) {
        float f;
        float f2;
        float f3;
        float f4 = sFPersistence.persist("R", this.r);
        if (this.equals(f4, f3 = sFPersistence.persist("G", this.g), f2 = sFPersistence.persist("B", this.b), f = sFPersistence.persist("A", this.a))) {
            return this;
        }
        assert (!sFPersistence.isWriting());
        return new SFColorRGBA(f4, f3, f2, f);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return false;
    }

    private SFColorRGBA() {
        this.b = 1.0f;
        this.g = 1.0f;
        this.r = 1.0f;
        this.a = 1.0f;
    }

    public int compareTo(SFColorRGBA sFColorRGBA) {
        if (this.ccode > sFColorRGBA.getIntegerCode()) {
            return 1;
        }
        if (this.ccode == sFColorRGBA.getIntegerCode()) {
            return 0;
        }
        return -1;
    }

    public int compareTo(long l) {
        if (this.ccode > l) {
            return 1;
        }
        if (this.ccode == l) {
            return 0;
        }
        return -1;
    }

    public int compareTo(float f, float f2, float f3, float f4) {
        return this.compareTo(SFColorRGBA.getIntegerCode(f, f2, f3, f4));
    }
}

