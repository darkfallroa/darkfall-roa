// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;

public class kpy {
    public final kpv azpi;
    protected SFComponent azpj;

    public kpy(kpv kpv2) {
        this.azpi = kpv2;
    }

    public void aaf(int n, int n2, int n3, int n4) {
        int n5 = this.azpi.aal(SFDimension.HORIZONTAL).deb(n2);
        int n6 = this.azpi.aal(SFDimension.VERTICAL).deb(n);
        int n7 = this.azpi.aal(SFDimension.HORIZONTAL).oyc();
        for (int i = n; i <= n3; ++i) {
            int n8 = this.azpi.aal(SFDimension.VERTICAL).dea(i);
            this.aaa(n, n2, i, n4, n5, n6, n7, n8);
            n6 += n8;
        }
    }

    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        for (int i = n2; i <= n4; ++i) {
            int n9 = this.azpi.aal(SFDimension.HORIZONTAL).dea(i);
            this.aac(n, n2, n3, i, n5, n6, n7, n8);
            n5 += n9;
        }
    }

    public void aac(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.azpj = this.azpi.aid(n3 - n, n4 - n2);
        if (this.azpj != null) {
            this.azpj.aaj(n5, n6, n7, n8);
        }
    }
}

