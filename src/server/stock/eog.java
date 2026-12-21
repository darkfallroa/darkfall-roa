// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eog {
    public static final int ful = 65536;
    public static final int fum = 32768;
    public static final int fun = Integer.MAX_VALUE;
    public static final int fuo = Integer.MIN_VALUE;
    public static final int fup = 0x3FFFFFFF;
    public static final int fuq = -1073741823;
    public int x = 0;
    public int y = 0;
    public int fur = 0;

    public eog() {
    }

    public eog(SFVector3 sFVector3) {
        this.set(sFVector3);
    }

    public eog(eog eog2) {
        this.x = eog2.x;
        this.y = eog2.y;
        this.fur = eog2.fur;
    }

    public eog(int n2, int n3, int n4) {
        this.a(n2);
        this.b(n3);
        this.c(n4);
    }

    public boolean aFo() {
        if (this.x < -1073741823 || this.x > 0x3FFFFFFF) {
            return false;
        }
        if (this.y < -1073741823 || this.y > 0x3FFFFFFF) {
            return false;
        }
        return this.fur >= -1073741823 && this.fur <= 0x3FFFFFFF;
    }

    public void a(int n2) {
        this.x = n2;
    }

    public int getX() {
        return this.x;
    }

    public void b(int n2) {
        this.y = n2;
    }

    public int getY() {
        return this.y;
    }

    public void c(int n2) {
        this.fur = n2;
    }

    public int g() {
        return this.fur;
    }

    public void nullify() {
        this.fur = 0;
        this.y = 0;
        this.x = 0;
    }

    public void b(eog eog2) {
        this.x = eog2.getX();
        this.y = eog2.getY();
        this.fur = eog2.g();
    }

    public void set(SFVector3 sFVector3) {
        this.x = (int)(65536.0f * sFVector3.x);
        this.y = (int)(65536.0f * sFVector3.y);
        this.fur = (int)(65536.0f * sFVector3.z);
    }

    public SFVector3 aFp() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)this.x / 65536.0f;
        sFVector3.y = (float)this.y / 65536.0f;
        sFVector3.z = (float)this.fur / 65536.0f;
        return sFVector3;
    }

    public void c(eog eog2) {
        this.x += eog2.x;
        this.y += eog2.y;
        this.fur += eog2.fur;
    }

    public void d(eog eog2) {
        this.x -= eog2.x;
        this.y -= eog2.y;
        this.fur -= eog2.fur;
    }

    public float length() {
        double d2 = this.x;
        double d3 = this.y;
        double d4 = this.fur;
        double d5 = d2 * d2 + d3 * d3 + d4 * d4;
        return (float)(Math.sqrt(d5) / 65536.0);
    }

    public static final float a(eog eog2, eog eog3) {
        double d2 = eog3.x - eog2.x;
        double d3 = eog3.y - eog2.y;
        double d4 = eog3.fur - eog2.fur;
        double d5 = d2 * d2 + d3 * d3 + d4 * d4;
        return (float)(Math.sqrt(d5) / 65536.0);
    }

    public float aFq() {
        double d2 = this.x;
        double d3 = this.y;
        double d4 = this.fur;
        double d5 = d2 * d2 + d3 * d3 + d4 * d4;
        return (float)(d5 / 65536.0);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        eog eog2 = (eog)object;
        if (this.x != eog2.x) {
            return false;
        }
        if (this.y != eog2.y) {
            return false;
        }
        return this.fur == eog2.fur;
    }

    public eog aFr() {
        eog eog2 = new eog();
        eog2.x = this.x;
        eog2.y = this.y;
        eog2.fur = this.fur;
        return eog2;
    }

    public void e(eog eog2) {
        this.x = eog2.x;
        this.y = eog2.y;
        this.fur = eog2.fur;
    }

    public String toString() {
        return "[" + this.x + "," + this.y + "," + this.fur + "]";
    }

    public boolean isZero() {
        return this.x == 0 && this.y == 0 && this.fur == 0;
    }

    public void setZero() {
        this.fur = 0;
        this.y = 0;
        this.x = 0;
    }
}

