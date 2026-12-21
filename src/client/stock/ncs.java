// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class ncs
implements ndb {
    private ArrayList bons = new ArrayList();
    private int aqia = 0;
    private int aqib = 0;

    public ncs() {
        this(0, 0);
    }

    public ncs(int n, int n2) {
        this.aab(n, n2);
    }

    public ncs(Object[][] objectArray) {
        this(objectArray.length, objectArray[0].length);
        for (int i = 0; i < this.aqib; ++i) {
            for (int j = 0; j < this.aqia; ++j) {
                this.aaa(i, j, objectArray[i][j]);
            }
        }
    }

    @Override
    public final int getRowCount() {
        return this.aqib;
    }

    @Override
    public final int pbg() {
        return this.aqia;
    }

    @Override
    public final void aab(int n, int n2) {
        assert (n >= 0);
        assert (n2 >= 0);
        if (n != this.aqib || n2 != this.aqia) {
            int n3;
            int n4 = n * n2;
            ArrayList arrayList = new ArrayList(n4);
            for (n3 = 0; n3 < n4; ++n3) {
                arrayList.add(null);
            }
            n3 = Math.min(n, this.aqib);
            int n5 = Math.min(n2, this.aqia);
            for (int i = 0; i < n3; ++i) {
                for (int j = 0; j < n5; ++j) {
                    Object e = this.bons.get(i * this.aqia + j);
                    arrayList.set(i * n2 + j, e);
                }
            }
            this.bons = arrayList;
            this.aqib = n;
            this.aqia = n2;
        }
    }

    @Override
    public final Object ajm(int n, int n2) {
        assert (n >= 0 && n < this.aqib);
        assert (n2 >= 0 && n2 < this.aqia);
        return this.bons.get(n * this.aqia + n2);
    }

    @Override
    public final void aaa(int n, int n2, Object object) {
        assert (n >= 0 && n < this.aqib);
        assert (n2 >= 0 && n2 < this.aqia);
        this.bons.set(n * this.aqia + n2, object);
    }
}

