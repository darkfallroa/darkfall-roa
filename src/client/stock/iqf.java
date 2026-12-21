// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iqf
extends ipi {
    private ndo armc;
    private ndo armd;
    private ndo arme;
    private kay armf;

    public iqf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hsc hsc2, hry hry2, boolean bl, boolean bl2, boolean bl3, boolean bl4, ndo ndo2, ndo ndo3, ndo ndo4) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hsc2, hry2, bl, bl2, bl3, bl4);
        this.armc = ndo2;
        this.armd = ndo3;
        this.arme = ndo4;
        this.armf = new kay(sFGuiDarkfall, null, SFPoint.ZERO, sFSize);
        this.aal(this.armf);
        this.armf.aaa(sFGuiDarkfall.awyn);
        this.armf.ovy();
        if (this.arke != null) {
            this.arke.aaa(new SFColorRGBA(10, 10, 10, 100), sFGuiDarkfall.annr.awhl);
        }
    }

    @Override
    protected kyo bcm(boolean bl) {
        if (!this.nga().mjc() || this.ngb() == null || bl) {
            return null;
        }
        SFRectangle sFRectangle = this.getClientRect();
        SFPoint sFPoint = new SFPoint(sFRectangle.W * 2 / 3, sFRectangle.H * 2 / 3);
        kyp kyp2 = new kyp(this.nfs().awtk.awin, SFColorFactory$Color.WHITE.getColor(), SFColorFactory$Color.WHITE.getColor().newShiftedBy(this.nfs().awtk.awnm), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.nfs().awtk.awni);
        kyo kyo2 = new kyo(this.axfv, null, new SFPoint(0, sFPoint.Y), new SFSize(sFRectangle.W - 4, 16), kyp2, "");
        this.aal(kyo2);
        return kyo2;
    }

    @Override
    protected void ngm() {
        String string = Integer.toString(this.gjm);
        this.arke.bdy(string);
        SFSize sFSize = this.axfv.aaa(this.arke.prc().bapz, string);
        this.arke.aak(sFSize.aau(new SFSize(3, 0)));
        int n = this.ovt() - this.arke.ovt() - 4;
        this.arke.ddu(n);
    }

    @Override
    public boolean agi(int n, int n2) {
        return this.ovw().contains(n, n2);
    }

    @Override
    public void lyq() {
        if (this.axfv.pad() && this.armd != null) {
            this.armd.aab(this);
        }
        if (this.axfv.paf() && this.armc != null) {
            this.armc.aab(this);
        }
        super.lyq();
    }

    @Override
    public void lyr() {
        if (this.axfv.pae() && this.arme != null) {
            this.arme.aab(this);
        }
        super.lyr();
    }
}

