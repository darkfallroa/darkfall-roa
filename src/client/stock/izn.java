// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class izn
extends kzf {
    private static final int cuwh = 12;
    private static final int cuwi = 460;
    private static final int cuwj = 447;
    public static final String aswf = "gui/quest_tab/questtab_icon_";
    public static final String aswg = "gui/quest_tab/questtab_heading_";
    private final ndk aswh = new izo(this);
    public final lgj aswi;
    boolean Initialized;
    final izs aswj;
    private izp[] aswk = new izp[0];
    private int[] aswl;
    private int aswm;

    nkh aaa(cbi cbi2, String string) {
        if (!SFGamelogicInfo.sby().adz(cbi2.fjb(), SFResourceConstants.unl)) {
            return nkh.btxu;
        }
        Object object = cbi2.fja().btxv;
        if (object == null) {
            return nkh.btxu;
        }
        object = string + lqq.bfj((String)object) + ".dds";
        return new nkh(64, 64, (String)object);
    }

    protected izn(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, izs izs2, nky nky2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, izs2, new lgk(nky2, 2));
    }

    protected izn(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, izs izs2, lgj lgj2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, izs2.asxb, lgj2, new int[]{300, 150});
        this.aswj = izs2;
        this.aswi = lgj2;
        this.bgl(false);
    }

    public final void dar(int n) {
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
        for (int i = 0; i < this.aswk.length; ++i) {
            if (this.aswk[i] == null) continue;
            this.aswk[i].dispose();
            this.aswk[i] = null;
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
        int n6 = this.aswk.length;
        if (n5 != n6) {
            for (int i = n5; i < n6; ++i) {
                this.aswk[i].dispose();
                this.aswk[i] = null;
            }
            izp[] izpArray = new izp[n5];
            System.arraycopy(this.aswk, 0, izpArray, 0, Math.min(n6, n5));
            this.aswk = izpArray;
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
        cbi cbi2 = (cbi)this.dhx(n + n9);
        assert (cbi2 != null);
        if (this.aswk[n9] == null || !this.aab(cbi2).isAssignableFrom(this.aswk[n9].getClass())) {
            if (this.aswk[n9] != null) {
                this.aswk[n9].dispose();
            }
            izp izp2 = this.aac(cbi2) ? new izr(this, n9) : new izq(this, n9);
            this.aswk[n9] = izp2;
        }
        this.aswl[0] = n7 - this.aswm;
        this.aswk[n9].aaa(cbi2, n + n9, n5, n6, this.aswl, n7, n8);
    }

    private Class aab(cbi cbi2) {
        return this.aac(cbi2) ? izr.class : izq.class;
    }

    protected int aaa(int n, cbi cbi2) {
        assert (nfe.dwt(n));
        return this.aac(cbi2) ? 80 : 37;
    }

    protected final boolean aac(cbi cbi2) {
        return this.aswi.bbwi.aca(cbi2);
    }

    protected final SFGuiDarkfall nqy() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nqz() {
        return this.nqy().mfz();
    }

    private void bal(boolean bl) {
        this.prj().aaa(bl, this.aswh);
    }

    @Override
    protected /* synthetic */ int aaf(int n, Object object) {
        return this.aaa(n, (cbi)object);
    }
}

