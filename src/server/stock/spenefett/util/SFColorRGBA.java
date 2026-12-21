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
implements djv,
IPersistable {
    private static final djs Out = djs.esX;
    public static final SFColorRGBA BRIGHT_WHITE = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    public static final SFColorRGBA BRIGHT_WHITE_TRANSPARENT = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f);
    public static final SFColorRGBA BLACK = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
    public static final SFColorRGBA BLACK_TRANSPARENT = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
    public static final SFColorRGBA COLORSHIFT_NEUTRAL = BRIGHT_WHITE;
    public static final IPersistor Persistor = new ign();
    public final float a;
    public final float r;
    public final float g;
    public final float b;

    public static SFColorRGBA fromString(String string) {
        if (string.charAt(0) != '[') {
            return null;
        }
        int n2 = string.length() - 1;
        if (string.charAt(n2) != ']') {
            return null;
        }
        String string2 = string.substring(1, n2);
        return SFColorRGBA.parseColorRGBA(string2);
    }

    public static SFColorRGBA parseColorRGBA(String string) {
        int n2;
        if (string.startsWith("[")) {
            string = string.substring(1);
        }
        if (string.endsWith("]")) {
            string = string.substring(0, string.length() - 1);
        }
        if ((n2 = string.indexOf(44)) == -1) {
            throw new NumberFormatException("expected comma");
        }
        int n3 = string.indexOf(44, n2 + 1);
        if (n3 == -1) {
            throw new NumberFormatException("expected comma");
        }
        int n4 = string.indexOf(44, n3 + 1);
        if (n4 == -1) {
            throw new NumberFormatException("expected comma");
        }
        String string2 = string.substring(0, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        string2 = string.substring(n3 + 1, n4);
        float f4 = Float.parseFloat(string2.trim());
        string2 = string.substring(n4 + 1);
        float f5 = Float.parseFloat(string2.trim());
        return new SFColorRGBA(f2, f3, f4, f5, true);
    }

    public static SFColorRGBA parseColorRGBA_NoException(String string) {
        int n2 = string.indexOf(44);
        if (n2 == -1) {
            dkh.c(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        int n3 = string.indexOf(44, n2 + 1);
        if (n3 == -1) {
            dkh.c(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        int n4 = string.indexOf(44, n3 + 1);
        if (n4 == -1) {
            dkh.c(5, "SFColorRGBA", "parseColorRGBA_NoException() Expected comma.");
            return null;
        }
        String string2 = string.substring(0, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        string2 = string.substring(n3 + 1, n4);
        float f4 = Float.parseFloat(string2.trim());
        string2 = string.substring(n4 + 1);
        float f5 = Float.parseFloat(string2.trim());
        return new SFColorRGBA(f2, f3, f4, f5, true);
    }

    public static SFColorRGBA randomColorFromMinMax(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        if (sFColorRGBA == null || sFColorRGBA2 == null) {
            assert (false);
            return new SFColorRGBA();
        }
        float f2 = sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * (float)Math.random();
        float f3 = sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * (float)Math.random();
        float f4 = sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * (float)Math.random();
        float f5 = sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * (float)Math.random();
        return new SFColorRGBA(f2, f3, f4, f5);
    }

    public SFColorRGBA(float f2, float f3, float f4, float f5) {
        assert (f5 >= 0.0f && f5 <= 1.0f) : f5;
        assert (f2 >= 0.0f && f2 <= 1.0f) : f2;
        assert (f3 >= 0.0f && f3 <= 1.0f) : f3;
        assert (f4 >= 0.0f && f4 <= 1.0f) : f4;
        this.a = f5;
        this.r = f2;
        this.g = f3;
        this.b = f4;
    }

    public Color getColor() {
        return new Color(this.r, this.g, this.b, this.a);
    }

    public lkp getVector4() {
        return new lkp(this.a, this.r, this.g, this.b);
    }

    public SFColorRGBA(float f2, float f3, float f4, float f5, boolean bl2) {
        assert (bl2);
        this.a = f5;
        this.r = f2;
        this.g = f3;
        this.b = f4;
    }

    public SFColorRGBA(SFColorRGBA sFColorRGBA) {
        this.r = sFColorRGBA.r;
        this.g = sFColorRGBA.g;
        this.b = sFColorRGBA.b;
        this.a = sFColorRGBA.a;
    }

    public SFColorRGBA(Color color) {
        this.r = (float)color.getRed() / 255.0f;
        this.g = (float)color.getGreen() / 255.0f;
        this.b = (float)color.getBlue() / 255.0f;
        this.a = 1.0f;
    }

    public SFColorRGBA(float f2, float f3, float f4) {
        this(f2, f3, f4, 1.0f);
    }

    public final SFColorRGBA newShiftedBy(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(COLORSHIFT_NEUTRAL)) {
            return this;
        }
        return new SFColorRGBA(this.r * sFColorRGBA.r, this.g * sFColorRGBA.g, this.b * sFColorRGBA.b, this.a * sFColorRGBA.a, true);
    }

    public final SFColorRGBA newShiftedRGB(float f2) {
        return new SFColorRGBA(this.r * f2, this.g * f2, this.b * f2, this.a, true);
    }

    public final SFColorRGBA newColorshiftFor(SFColorRGBA sFColorRGBA) {
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(sFColorRGBA.r / this.r, sFColorRGBA.g / this.g, sFColorRGBA.b / this.b, sFColorRGBA.a / this.a, true);
        assert (this.newShiftedBy(sFColorRGBA2).equals(sFColorRGBA));
        return sFColorRGBA2;
    }

    public static final SFColorRGBA newAverage(SFColorRGBA[] sFColorRGBAArray) {
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        for (int i2 = 0; i2 < sFColorRGBAArray.length; ++i2) {
            f2 += sFColorRGBAArray[i2].r;
            f3 += sFColorRGBAArray[i2].g;
            f4 += sFColorRGBAArray[i2].b;
            f5 += sFColorRGBAArray[i2].a;
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(f2 /= (float)sFColorRGBAArray.length, f3 /= (float)sFColorRGBAArray.length, f4 /= (float)sFColorRGBAArray.length, f5 /= (float)sFColorRGBAArray.length, true);
        sFColorRGBA = sFColorRGBA.newValid();
        return sFColorRGBA;
    }

    public final boolean equals(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA == this) {
            return true;
        }
        return this.equals(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
    }

    public final boolean equals(float f2, float f3, float f4, float f5) {
        return koz.E(this.r, f2) && koz.E(this.g, f3) && koz.E(this.b, f4) && koz.E(this.a, f5);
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
        float f2 = this.r;
        float f3 = this.g;
        float f4 = this.b;
        float f5 = this.a;
        boolean bl2 = false;
        if (f2 < 0.0f) {
            f2 = 0.0f;
            bl2 = true;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
            bl2 = true;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
            bl2 = true;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
            bl2 = true;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
            bl2 = true;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
            bl2 = true;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
            bl2 = true;
        } else if (f5 > 1.0f) {
            f5 = 1.0f;
            bl2 = true;
        }
        if (!bl2) {
            return this;
        }
        return new SFColorRGBA(f2, f3, f4, f5);
    }

    public final String toString() {
        DecimalFormat decimalFormat = kax.pY("#0.00");
        return "[" + decimalFormat.format(this.r) + ", " + decimalFormat.format(this.g) + ", " + decimalFormat.format(this.b) + ", " + decimalFormat.format(this.a) + "]";
    }

    public static SFColorRGBA newLerp(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, float f2) {
        float f3 = sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * f2;
        float f4 = sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * f2;
        float f5 = sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * f2;
        float f6 = sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * f2;
        return new SFColorRGBA(f3, f4, f5, f6, true);
    }

    public static boolean isAGreaterThanB(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        return (sFColorRGBA.r + sFColorRGBA.g + sFColorRGBA.b + sFColorRGBA.a) / 4.0f >= (sFColorRGBA2.r + sFColorRGBA2.g + sFColorRGBA2.b + sFColorRGBA2.a) / 4.0f;
    }

    public float distance(SFColorRGBA sFColorRGBA) {
        double d2 = this.r - sFColorRGBA.r;
        double d3 = this.g - sFColorRGBA.g;
        double d4 = this.b - sFColorRGBA.b;
        double d5 = this.a - sFColorRGBA.a;
        double d6 = d2 * d2 + d3 * d3 + d4 * d4 + d5 * d5;
        d6 = Math.sqrt(d6);
        return (float)d6;
    }

    public IPersistable persistablePersist(SFPersistence sFPersistence) {
        float f2;
        float f3;
        float f4;
        float f5 = sFPersistence.persist("R", this.r);
        if (this.equals(f5, f4 = sFPersistence.persist("G", this.g), f3 = sFPersistence.persist("B", this.b), f2 = sFPersistence.persist("A", this.a))) {
            return this;
        }
        assert (!sFPersistence.isWriting());
        return new SFColorRGBA(f5, f4, f3, f2);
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
}

