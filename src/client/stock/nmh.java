// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmh {
    public float btms = 0.0f;
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;

    public nmh() {
    }

    public nmh(float f, float f2, float f3, float f4) {
        this.btms = f;
        this.x = f2;
        this.y = f3;
        this.z = f4;
    }

    public nmh(nmh nmh2) {
        if (nmh2 != null) {
            this.btms = nmh2.btms;
            this.x = nmh2.x;
            this.y = nmh2.y;
            this.z = nmh2.z;
        }
    }

    public float qan() {
        return this.btms;
    }

    public void ayb(float f) {
        this.btms = f;
    }

    public void setX(float f) {
        this.x = f;
    }

    public float getX() {
        return this.x;
    }

    public void setY(float f) {
        this.y = f;
    }

    public float getY() {
        return this.y;
    }

    public void setZ(float f) {
        this.z = f;
    }

    public float getZ() {
        return this.z;
    }

    public void aah(nmh nmh2) {
        this.btms += nmh2.btms;
        this.x += nmh2.x;
        this.y += nmh2.y;
        this.z += nmh2.z;
    }

    public void aai(nmh nmh2) {
        this.btms -= nmh2.btms;
        this.x -= nmh2.x;
        this.y -= nmh2.y;
        this.z -= nmh2.z;
    }

    public String toString() {
        return "[" + this.x + "," + this.y + "," + this.z + "," + this.btms + "]";
    }

    public void aaj(nmh nmh2) {
        this.btms = nmh2.qan();
        this.x = nmh2.getX();
        this.y = nmh2.getY();
        this.z = nmh2.getZ();
    }

    public void scale(float f) {
        this.btms *= f;
        this.x *= f;
        this.y *= f;
        this.z *= f;
    }

    public float length() {
        return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }

    public void normalize() {
        float f = this.length();
        if (Math.abs(f) > 0.0f) {
            this.btms /= f;
            this.x /= f;
            this.y /= f;
            this.z /= f;
        }
    }

    public boolean isAbsoluteZero() {
        return this.x == 0.0f && this.y == 0.0f && this.z == 0.0f && this.btms == 0.0f;
    }

    public boolean equals(Object object) {
        if (object instanceof nmh) {
            nmh nmh2 = (nmh)object;
            if (this.x == nmh2.x && this.y == nmh2.y && this.z == nmh2.z && this.btms == nmh2.btms) {
                return true;
            }
        }
        return false;
    }

    public nmh slz() {
        nmh nmh2 = new nmh();
        nmh2.btms = this.btms;
        nmh2.x = this.x;
        nmh2.y = this.y;
        nmh2.z = this.z;
        return nmh2;
    }
}

