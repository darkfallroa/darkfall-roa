// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class kzt {
    private int ResourceType = -1;
    private jie[] kRx = null;
    private irl kRy = null;

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public jie[] cjh() {
        return this.kRx;
    }

    public void a(jie[] jieArray) {
        this.kRx = jieArray;
    }

    public void e(jie jie2) {
        assert (this.kRx != null);
        jie[] jieArray = new jie[this.kRx.length + 1];
        for (jie jieArray[var3_3] : this.kRx) {
        }
        jieArray[this.kRx.length] = jie2;
        this.kRx = jieArray;
    }

    public kzt cji() {
        kzt kzt2;
        block3: {
            assert (this.kRx != null);
            kzt2 = null;
            try {
                Class<?> clazz = this.getClass();
                kzt2 = (kzt)clazz.newInstance();
                this.b(kzt2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFPaperdollItem", "createCopy() Unable to create copy of paperdollitem.");
                dkh.c(5, "SFPaperdollItem", "createCopy() Exception: " + exception);
                if (s) break block3;
                throw new AssertionError();
            }
        }
        return kzt2;
    }

    public String aSr() {
        String string = this.getResourceName();
        return string.substring(2, string.length());
    }

    public final SFPaperdollConstants$LayerTypes zr() {
        cex cex2 = (cex)hsj.bvJ().pi(this.ResourceType);
        if (cex2 == null) {
            return null;
        }
        return cex2.zr();
    }

    public jie a(SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes, int n2) {
        int n3 = this.kRx.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.kRx[i2].bQk() != sFMeshItem$MeshItemTypes || this.kRx[i2].wc() != n2) continue;
            return this.kRx[i2];
        }
        return null;
    }

    public final irl cjj() {
        if (this.kRy == null) {
            this.kRy = this.aSs();
        }
        return this.kRy;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public void f(jie jie2) {
        assert (this.kRx != null);
        int n2 = -1;
        int n3 = this.kRx.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!this.kRx[i2].equals(jie2)) continue;
            n2 = i2;
        }
        if (n2 < 0) {
            return;
        }
        jie[] jieArray = new jie[this.kRx.length - 1];
        n3 = 0;
        int n4 = this.kRx.length;
        for (int i3 = 0; i3 < n4; ++i3) {
            if (i3 == n2) continue;
            jieArray[n3] = this.kRx[i3];
            ++n3;
        }
        this.kRx = jieArray;
    }

    public void a(eec eec2) {
        assert (this.kRx != null);
        if (eec2 == null) {
            return;
        }
        if (this.kRx != null) {
            int n2 = this.kRx.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.kRx[i2] instanceof gxi) {
                    ((gxi)this.kRx[i2]).a(eec2);
                    continue;
                }
                if (!(this.kRx[i2] instanceof cca)) continue;
                ((cca)this.kRx[i2]).a(eec2);
            }
        }
    }

    public String toString() {
        return "SFPaperdollItem: Resource='" + hsj.bvJ().getName(this.ResourceType) + "'";
    }

    protected void b(kzt kzt2) {
        kzt2.S(this.ResourceType);
        if (this.kRx != null) {
            jie[] jieArray = new jie[this.kRx.length];
            int n2 = this.kRx.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                jieArray[i2] = this.kRx[i2].bQm();
            }
            kzt2.a(jieArray);
        }
    }

    protected irl aSs() {
        return new irl(this.ResourceType);
    }
}

