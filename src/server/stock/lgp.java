// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class lgp
implements grp {
    private ArrayList liG = new ArrayList();
    private int liH = 0;
    private int iSK = 0;

    public lgp() {
        this(0, 0);
    }

    public lgp(int n2, int n3) {
        this.resize(n2, n3);
    }

    public lgp(Object[][] objectArray) {
        this(objectArray.length, objectArray[0].length);
        for (int i2 = 0; i2 < this.iSK; ++i2) {
            for (int i3 = 0; i3 < this.liH; ++i3) {
                this.a(i2, i3, objectArray[i2][i3]);
            }
        }
    }

    @Override
    public final int getRowCount() {
        return this.iSK;
    }

    @Override
    public final int Od() {
        return this.liH;
    }

    @Override
    public final void resize(int n2, int n3) {
        assert (n2 >= 0);
        assert (n3 >= 0);
        if (n2 != this.iSK || n3 != this.liH) {
            int n4;
            int n5 = n2 * n3;
            ArrayList arrayList = new ArrayList(n5);
            for (n4 = 0; n4 < n5; ++n4) {
                arrayList.add(null);
            }
            n4 = Math.min(n2, this.iSK);
            int n6 = Math.min(n3, this.liH);
            for (int i2 = 0; i2 < n4; ++i2) {
                for (int i3 = 0; i3 < n6; ++i3) {
                    Object e2 = this.liG.get(i2 * this.liH + i3);
                    arrayList.set(i2 * n3 + i3, e2);
                }
            }
            this.liG = arrayList;
            this.iSK = n2;
            this.liH = n3;
        }
    }

    @Override
    public final Object bz(int n2, int n3) {
        assert (n2 >= 0 && n2 < this.iSK);
        assert (n3 >= 0 && n3 < this.liH);
        return this.liG.get(n2 * this.liH + n3);
    }

    @Override
    public final void a(int n2, int n3, Object object) {
        assert (n2 >= 0 && n2 < this.iSK);
        assert (n3 >= 0 && n3 < this.liH);
        this.liG.set(n2 * this.liH + n3, object);
    }
}

