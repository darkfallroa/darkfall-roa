// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lkp {
    public float jxk = 0.0f;
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;

    public lkp() {
    }

    public lkp(float f2, float f3, float f4, float f5) {
        this.jxk = f2;
        this.x = f3;
        this.y = f4;
        this.z = f5;
    }

    public lkp(lkp lkp2) {
        if (lkp2 != null) {
            this.jxk = lkp2.jxk;
            this.x = lkp2.x;
            this.y = lkp2.y;
            this.z = lkp2.z;
        }
    }

    public float bCS() {
        return this.jxk;
    }

    public void iF(float f2) {
        this.jxk = f2;
    }

    public void setX(float f2) {
        this.x = f2;
    }

    public float getX() {
        return this.x;
    }

    public void setY(float f2) {
        this.y = f2;
    }

    public float getY() {
        return this.y;
    }

    public void setZ(float f2) {
        this.z = f2;
    }

    public float getZ() {
        return this.z;
    }

    public void g(lkp lkp2) {
        this.jxk += lkp2.jxk;
        this.x += lkp2.x;
        this.y += lkp2.y;
        this.z += lkp2.z;
    }

    public void h(lkp lkp2) {
        this.jxk -= lkp2.jxk;
        this.x -= lkp2.x;
        this.y -= lkp2.y;
        this.z -= lkp2.z;
    }

    public String toString() {
        return "[" + this.x + "," + this.y + "," + this.z + "," + this.jxk + "]";
    }

    public void i(lkp lkp2) {
        this.jxk = lkp2.bCS();
        this.x = lkp2.getX();
        this.y = lkp2.getY();
        this.z = lkp2.getZ();
    }

    public void scale(float f2) {
        this.jxk *= f2;
        this.x *= f2;
        this.y *= f2;
        this.z *= f2;
    }

    public float length() {
        return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }

    public void normalize() {
        float f2 = this.length();
        if (Math.abs(f2) > 0.0f) {
            this.jxk /= f2;
            this.x /= f2;
            this.y /= f2;
            this.z /= f2;
        }
    }

    public boolean isAbsoluteZero() {
        return this.x == 0.0f && this.y == 0.0f && this.z == 0.0f && this.jxk == 0.0f;
    }

    public boolean equals(Object object) {
        if (object instanceof lkp) {
            lkp lkp2 = (lkp)object;
            if (this.x == lkp2.x && this.y == lkp2.y && this.z == lkp2.z && this.jxk == lkp2.jxk) {
                return true;
            }
        }
        return false;
    }

    public lkp cmV() {
        lkp lkp2 = new lkp();
        lkp2.jxk = this.jxk;
        lkp2.x = this.x;
        lkp2.y = this.y;
        lkp2.z = this.z;
        return lkp2;
    }
}

