// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.io.Serializable;

public class SFVector2
implements Serializable {
    public float x;
    public float y;
    public static final SFVector2 ZERO = new SFVector2(0.0f, 0.0f);

    public SFVector2() {
    }

    public SFVector2(float f2, float f3) {
        this.x = f2;
        this.y = f3;
    }

    public SFVector2(SFVector2 sFVector2) {
        if (sFVector2 != null) {
            this.x = sFVector2.x;
            this.y = sFVector2.y;
        }
    }

    public void set(float f2, float f3) {
        this.x = f2;
        this.y = f3;
    }

    public final void copyFrom(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return;
        }
        this.x = sFVector2.x;
        this.y = sFVector2.y;
    }

    public float getX() {
        return this.x;
    }

    public final void setX(float f2) {
        this.x = f2;
    }

    public float getY() {
        return this.y;
    }

    public final void setY(float f2) {
        this.y = f2;
    }

    public final void add(SFVector2 sFVector2) {
        this.x += sFVector2.x;
        this.y += sFVector2.y;
    }

    public final float length() {
        return (float)Math.sqrt(this.x * this.x + this.y * this.y);
    }

    public final float lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }

    public final SFVector2 distance(SFVector2 sFVector2) {
        return new SFVector2(this.x - sFVector2.x, this.y - sFVector2.y);
    }

    public final float distanceLength(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return 0.0f;
        }
        float f2 = this.x - sFVector2.x;
        float f3 = this.y - sFVector2.y;
        return (float)Math.sqrt(f2 * f2 + f3 * f3);
    }

    public final float distanceLengthSquared(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return 0.0f;
        }
        float f2 = this.x - sFVector2.x;
        float f3 = this.y - sFVector2.y;
        return f2 * f2 + f3 * f3;
    }

    public final boolean equals(SFVector2 sFVector2) {
        return koz.E(this.x, sFVector2.x) && koz.E(this.y, sFVector2.y);
    }

    public final boolean equals(Object object) {
        if (object instanceof SFVector2) {
            return this.equals((SFVector2)object);
        }
        return false;
    }

    public String toString() {
        return "[" + this.x + "," + this.y + "]";
    }

    public static SFVector2 parseVector2(String string) {
        int n2;
        if (string.startsWith("[")) {
            string = string.substring(1, string.length());
        }
        if (string.endsWith("]")) {
            string = string.substring(0, string.length() - 1);
        }
        if ((n2 = string.indexOf(44)) == -1) {
            throw new NumberFormatException("expected comma");
        }
        String string2 = string.substring(0, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1);
        float f3 = Float.parseFloat(string2.trim());
        return new SFVector2(f2, f3);
    }
}

