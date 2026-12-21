// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sbf
extends koc {
    final int ctyp;
    final int ctyq;
    final kvo ctyr;
    final kvo ctys;
    final SFComponentText[] ctyt;
    boolean ctyu;
    final /* synthetic */ sbc ctyv;

    sbf(sbc sbc2, SFGuiDarkfall sFGuiDarkfall, int n, int n2, SFPoint sFPoint, int n3) {
        this.ctyv = sbc2;
        super(sFGuiDarkfall, null, sFPoint, new SFSize(n3, 52), sFGuiDarkfall.awym);
        this.ctyt = new SFComponentText[3];
        this.ctyp = n;
        this.ctyq = n2;
        this.ctyr = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n3, 52), sFGuiDarkfall.annr.awhl);
        this.aal(this.ctyr);
        this.ctyr.abw(sbc.ctxz);
        this.ctys = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 49), new SFSize(n3, 3), sFGuiDarkfall.annr.awhl);
        this.aal(this.ctys);
        this.ctys.abw(qto.cima);
        this.ctys.bew(true);
        for (int i = 0; i < this.ctyt.length; ++i) {
            this.ctyt[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(3, i * 16), new SFSize(n3 - 6, 16), sFGuiDarkfall.awwd, "");
            this.aal(this.ctyt[i]);
        }
    }

    void aab(String string, String string2, String string3, boolean bl, boolean bl2) {
        int n = (string.length() > 0 ? 1 : 0) + (string2.length() > 0 ? 1 : 0) + (string3.length() > 0 ? 1 : 0);
        int n2 = (52 - n * 16) / 2;
        n2 = this.aae(0, string, n2);
        n2 = this.aae(1, string2, n2);
        this.aae(2, string3, n2);
        this.ctyu = bl;
        this.bga(!bl);
        this.ctyr.abw(bl2 ? sbc.ctya : sbc.ctxz);
        this.ctys.bew(!bl2);
    }

    private int aae(int n, String string, int n2) {
        this.ctyt[n].bdx(string);
        this.ctyt[n].bew(string.length() == 0);
        if (string.length() == 0) {
            return n2;
        }
        this.ctyt[n].ahl(3, n2);
        return n2 + 16;
    }

    @Override
    public SFCursor mpq() {
        return this.ctyu ? this.axfv.axkp : super.mpq();
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.ctyu && !this.pjr()) {
            this.ctyv.arb(this.ctyp, this.ctyq);
        }
    }
}

