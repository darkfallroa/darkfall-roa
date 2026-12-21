// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class izt
extends kzf {
    int agbm = 1;
    private static final int cuwk = 146;
    private static final int cuwl = 24;
    Map cuwm = new HashMap();
    sdw cuwn = null;
    private final ndk asxk = new izu(this);
    final izy asxl;
    public final lgj asxm;
    boolean Initialized;
    private izv[] asxn = new izv[0];
    private int[] aswl;
    private int aswm;

    public final void aaa(Map map2, sdw sdw2) {
        this.cuwm = map2 == null ? new HashMap() : map2;
        this.cuwn = sdw2;
    }

    protected izt(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, izy izy2, nky nky2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, izy2, new lgk(nky2, 2));
    }

    private izt(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, izy izy2, lgj lgj2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, izy2.asyd, lgj2, new int[]{250, 75});
        this.asxl = izy2;
        this.asxm = lgj2;
        this.bgl(false);
    }

    public final lgj nra() {
        return (lgj)this.bavf;
    }

    public final void das(int n) {
        int n2 = this.bavh.oyc();
        int n3 = this.bavh.dee(0);
        int n4 = n2 - n3;
        n3 = n - n4;
        n3 = Math.max(n3, this.bavd.bavs.baza);
        this.bavh.aho(0, n3);
    }

    public final void dat(int n) {
        this.agbm = n;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        for (int i = 0; i < this.asxn.length; ++i) {
            if (this.asxn[i] == null) continue;
            this.asxn[i].dispose();
            this.asxn[i] = null;
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void aag(int n, int n2, int n3, int n4) {
        assert (this.Initialized);
        assert (n2 >= 0 && n2 <= n4);
        assert (n >= 0 && n <= n3);
        int n5 = n3 - n + 1;
        int n6 = this.asxn.length;
        if (n5 != n6) {
            for (int i = n5; i < n6; ++i) {
                this.asxn[i].dispose();
                this.asxn[i] = null;
            }
            izv[] izvArray = new izv[n5];
            System.arraycopy(this.asxn, 0, izvArray, 0, Math.min(n6, n5));
            this.asxn = izvArray;
        }
        int n7 = this.bavf.nqw();
        this.aswl = new int[n7];
        this.aswm = 0;
        for (int i = 1; i < this.aswl.length; ++i) {
            int n8;
            this.aswl[i] = n8 = this.aan(SFDimension.HORIZONTAL, i);
            this.aswm += n8;
        }
        super.aag(n, n2, n3, n4);
    }

    @Override
    protected void aab(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        assert (this.Initialized);
        assert (nfe.dwt(n2 + n4));
        int n9 = n3 - n;
        hry hry2 = (hry)this.dhx(n + n9);
        assert (hry2 != null);
        if (this.asxn[n9] == null || !this.aam(hry2).isAssignableFrom(this.asxn[n9].getClass())) {
            if (this.asxn[n9] != null) {
                this.asxn[n9].dispose();
            }
            izx izx2 = new izx(this, n9);
            this.asxn[n9] = izx2;
        }
        this.aswl[0] = n7 - this.aswm;
        this.asxn[n9].aaa(hry2, n + n9, n5, n6, this.aswl, n7, n8);
    }

    private Class aam(hry hry2) {
        assert (nfe.ahn(hry2));
        return izx.class;
    }

    protected int aab(int n, hry hry2) {
        assert (nfe.dwt(n));
        switch (n) {
            case 0: 
            case 1: {
                return 42;
            }
            case 2: 
            case 3: {
                return 20;
            }
            case 4: 
            case 5: {
                return 27;
            }
            case 6: 
            case 7: {
                return 48;
            }
        }
        return 55;
    }

    protected final boolean aan(hry hry2) {
        return hry2.miv() == null;
    }

    protected final SFGuiDarkfall nrb() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nrc() {
        return this.nrb().mfz();
    }

    private void bal(boolean bl) {
        this.prj().aaa(bl, this.asxk);
    }

    @Override
    protected /* synthetic */ int aaf(int n, Object object) {
        return this.aab(n, (hry)object);
    }
}

