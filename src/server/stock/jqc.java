// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class jqc {
    public static final int jNT = 1;
    public static final int jNU = 2;
    private List dzJ = null;

    public bqx FK(int n2) {
        if (this.dzJ == null) {
            return null;
        }
        int n3 = this.FL(n2);
        if (n3 >= 0) {
            return (bqx)this.dzJ.get(n3);
        }
        return null;
    }

    public bqx[] bTw() {
        bqx[] bqxArray = new bqx[this.dzJ.size()];
        for (int i2 = 0; i2 < this.dzJ.size(); ++i2) {
            bqxArray[i2] = ((bqx)this.dzJ.get(i2)).Vk();
        }
        return bqxArray;
    }

    public int c(bqx bqx2) {
        if (this.dzJ == null) {
            this.dzJ = kvs.Il(1);
            this.dzJ.add(bqx2);
            return 1;
        }
        int n2 = this.FL(bqx2.wc());
        if (n2 >= 0) {
            this.dzJ.set(n2, bqx2);
            return 2;
        }
        this.dzJ.add(bqx2);
        return 1;
    }

    public String toString() {
        if (this.dzJ == null) {
            return "SFShaderList: Shaders=null";
        }
        return "SFShaderList: Shaders=" + this.dzJ.size();
    }

    private int FL(int n2) {
        if (this.dzJ == null) {
            return -1;
        }
        bqx bqx2 = null;
        for (int i2 = 0; i2 < this.dzJ.size(); ++i2) {
            bqx2 = (bqx)this.dzJ.get(i2);
            if (bqx2.wc() != n2) continue;
            return i2;
        }
        return -1;
    }
}

