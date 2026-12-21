// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kqg
extends lev {
    private kqh azqj;
    private kcy azqk;
    private krg azql;
    private ndk[] azqm;
    private String[] cwxg;
    boolean[] cwxh;

    public kqg(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lew lew2, String[] stringArray, ndk[] ndkArray) {
        super(kbr2, string, sFPoint, sFSize, lew2, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Never);
        this.azqm = ndkArray;
        this.cwxg = stringArray;
        this.azqj = new kqh(this, stringArray);
        this.azqk = new kcy(this.azqj.aas(SFDimension.VERTICAL));
        this.azql = new krg(this.axfv, null, SFPoint.ZERO, sFSize, this.lyt().axcc, new krj[]{this.lyt().axcj}, new int[]{sFSize.W}, this.azqj, this.azqk);
        this.pvk().ouf().aaa(this.azql);
        this.pvl();
    }

    public void aaa(ndk[] ndkArray) {
        this.azqm = ndkArray;
    }

    public void aab(int n, SFColorRGBA sFColorRGBA) {
        this.azql.aac(n, sFColorRGBA);
    }

    public void aar(boolean[] blArray) {
        this.cwxh = blArray;
    }

    public String[] qhp() {
        return this.cwxg;
    }

    @Override
    public void lyq() {
        ndk ndk2;
        int n = this.azql.ply();
        if (n > -1 && n < this.azqm.length && (ndk2 = this.azqm[n]) != null) {
            ndk2.observeEvent();
            this.axfv.ozv();
        }
    }

    @Override
    public void cne() {
        this.azqm = null;
        super.cne();
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

