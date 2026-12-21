// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;

public class dan
implements Serializable {
    jad[] ekJ;
    private int size = 0;
    private float ekK = 0.5f;

    public dan() {
        this.ekJ = new jad[this.size];
    }

    public dan(int n2) {
        this.ekJ = new jad[n2];
    }

    public void eu(float f2) {
        this.ekK = f2;
    }

    public void ensureCapacity(int n2) {
        int n3 = this.ekJ.length;
        if (n2 > n3) {
            jad[] jadArray = this.ekJ;
            int n4 = n3 * 3 / 2 + 1;
            if (n4 < n2) {
                n4 = n2;
            }
            this.ekJ = new jad[n4];
            System.arraycopy(jadArray, 0, this.ekJ, 0, this.size);
        }
    }

    public int size() {
        return this.size;
    }

    public void trimToSize() {
        int n2 = this.ekJ.length;
        if (this.size < n2) {
            jad[] jadArray = this.ekJ;
            this.ekJ = new jad[this.size];
            System.arraycopy(jadArray, 0, this.ekJ, 0, this.size);
        }
    }

    public boolean c(jad jad2) {
        this.ensureCapacity(this.size + 1);
        this.ekJ[this.size++] = jad2;
        return true;
    }

    public jad nf(int n2) {
        this.ng(n2);
        return this.ekJ[n2];
    }

    public Object remove(int n2) {
        this.ng(n2);
        jad jad2 = this.ekJ[n2];
        int n3 = this.size - n2 - 1;
        if (n3 > 0) {
            System.arraycopy(this.ekJ, n2 + 1, this.ekJ, n2, n3);
        }
        this.ekJ[--this.size] = null;
        return jad2;
    }

    public void clear() {
        for (int i2 = 0; i2 < this.size; ++i2) {
            this.ekJ[i2] = null;
        }
        this.size = 0;
    }

    public jad[] amY() {
        jad[] jadArray = new jad[this.size];
        System.arraycopy(this.ekJ, 0, jadArray, 0, this.size);
        return jadArray;
    }

    private void ng(int n2) {
        if (n2 >= this.size || n2 < 0) {
            throw new IndexOutOfBoundsException("Index: " + n2 + ", Size: " + this.size);
        }
    }

    public boolean isEmpty() {
        return this.size == 0;
    }
}

