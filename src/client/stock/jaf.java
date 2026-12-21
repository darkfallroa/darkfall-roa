// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jaf
extends kzf {
    private static final int cuxc = 22;
    static final SFColorRGBA cuxd = new SFColorRGBA(0.45f, 0.45f, 0.45f, 1.0f);
    private final ndk aszc = new jag(this);
    final jal aszd;
    public final lgj asze;
    boolean Initialized;
    private jah[] aszf = new jah[0];
    private int[] aswl;
    private int aswm;

    public final boolean yjj() {
        for (jah jah2 : this.aszf) {
            if (jah2 == null || jah2.cuxe.ovr() || !jah2.cuxe.ovz()) continue;
            return true;
        }
        return false;
    }

    public jaf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jal jal2, nky nky2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, jal2, new lgk(nky2, 2));
    }

    private jaf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jal jal2, lgj lgj2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, jal2.aszx, lgj2, new int[]{300, 150});
        this.aszd = jal2;
        this.asze = lgj2;
        this.bgl(false);
    }

    public final lgj nrh() {
        return (lgj)this.bavf;
    }

    public final void dau(int n) {
        int n2 = this.bavh.oyc();
        int n3 = this.bavh.dee(0);
        int n4 = n2 - n3;
        n3 = n - n4;
        n3 = Math.max(n3, this.bavd.bavs.baza);
        this.bavh.aho(0, n3);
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
        for (int i = 0; i < this.aszf.length; ++i) {
            if (this.aszf[i] == null) continue;
            this.aszf[i].dispose();
            this.aszf[i] = null;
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
        int n6 = this.aszf.length;
        if (n5 != n6) {
            for (int i = n5; i < n6; ++i) {
                this.aszf[i].dispose();
                this.aszf[i] = null;
            }
            jah[] jahArray = new jah[n5];
            System.arraycopy(this.aszf, 0, jahArray, 0, Math.min(n6, n5));
            this.aszf = jahArray;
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
        if (this.aszf[n9] == null || !this.aam(hry2).isAssignableFrom(this.aszf[n9].getClass())) {
            if (this.aszf[n9] != null) {
                this.aszf[n9].dispose();
            }
            jah jah2 = this.aap(hry2) ? new jak(this, n9) : new jaj(this, n9);
            this.aszf[n9] = jah2;
        }
        this.aswl[0] = n7 - this.aswm;
        this.aszf[n9].aab(hry2, n + n9, n5, n6, this.aswl, n7, n8);
    }

    private Class aam(hry hry2) {
        return this.aap(hry2) ? jak.class : jaj.class;
    }

    protected int aab(int n, hry hry2) {
        assert (nfe.dwt(n));
        return this.aap(hry2) ? 56 : 37;
    }

    protected final boolean aap(hry hry2) {
        return hry2.miv() == null;
    }

    protected final SFGuiDarkfall nri() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nrj() {
        return this.nri().mfz();
    }

    private void bal(boolean bl) {
        this.prj().aaa(bl, this.aszc);
    }

    @Override
    protected /* synthetic */ int aaf(int n, Object object) {
        return this.aab(n, (hry)object);
    }
}

