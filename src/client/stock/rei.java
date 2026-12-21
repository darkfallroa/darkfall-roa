// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class rei
extends koc {
    final kvo cmci;
    final kvo cmcj;

    rei(qto qto2, SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint, boolean bl) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(450, 28), sFGuiDarkfall.awym);
        this.cmci = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(450, 28), sFGuiDarkfall.annr.awhl);
        this.aal(this.cmci);
        this.cmci.abw(qto.cmar);
        this.cmcj = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 2), new SFSize(3, 24), sFGuiDarkfall.annr.awhl);
        this.aal(this.cmcj);
        this.cmcj.abw(qto.cilw);
        qto2.cinn[n] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(6, 1), new SFSize(26, 26), nkh.btxu);
        this.aal(qto2.cinn[n]);
        qto2.cinm[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(40, 7), new SFSize(154, 14), sFGuiDarkfall.awvu, "");
        this.aal(qto2.cinm[n]);
        if (bl) {
            qto2.cinp[n] = new iuk(sFGuiDarkfall, null, new SFPoint(202, 10), new SFSize(80, 8), qto.aab(sFGuiDarkfall, sFGuiDarkfall.annr.amyv), 0.0f, 1.0f, 0.0f, nly.bube);
            this.aal(qto2.cinp[n]);
        }
        qto2.cino[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(290, 7), new SFSize(154, 14), sFGuiDarkfall.awvw, "");
        this.aal(qto2.cino[n]);
    }

    @Override
    public SFCursor mpq() {
        return this.axfv.axkp;
    }

    void aap(boolean bl) {
        this.cmcj.abw(bl ? qto.cilv : qto.cilw);
        this.cmci.abw(bl ? qto.cmas : qto.cmar);
    }
}

