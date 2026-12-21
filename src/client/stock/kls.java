// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kls
extends kay {
    private kvo axhh;
    private kvo cfyj;
    private SFComponentText azbh;
    private SFComponentText azbi;
    String edl;
    String edm;
    private boolean hovered;
    private boolean cfyk;
    final /* synthetic */ klo azbk;

    kls(klo klo2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.azbk = klo2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.hovered = false;
        this.cfyk = false;
        this.axhh = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.axhh);
        this.axhh.abw(sjj.cwcl);
        this.axhh.bew(true);
        this.cfyj = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
        this.aal(this.cfyj);
        this.cfyj.abw(sjj.cwbu);
        this.azbh = this.acb(0.0f, 0.5f);
        this.azbi = this.acb(0.5f, 0.5f);
    }

    private SFComponentText acb(float f, float f2) {
        SFComponentText sFComponentText = new SFComponentText(this.azbk.azao, "text", new SFPoint((int)((float)this.ovt() * f), 0), new SFSize((int)((float)this.ovt() * f2), this.ovu()), this.azbk.cfxm, "");
        this.aal(sFComponentText);
        return sFComponentText;
    }

    void ejs(int n) {
        this.ddw(n);
        this.moy();
    }

    void abz(String string, String string2) {
        this.edl = string;
        this.edm = string2;
        this.azbh.bdx(string.length() == 0 && string2.length() == 0 ? "(unknown)" : string);
        this.azbi.bdx(string2);
    }

    void aap(boolean bl) {
        this.cfyk = bl;
        this.vcm();
    }

    private void vcm() {
        if (this.cfyk) {
            this.axhh.abw(sjj.cwck);
            this.axhh.bew(false);
        } else if (this.hovered) {
            this.axhh.abw(sjj.cwcl);
            this.axhh.bew(false);
        } else {
            this.axhh.bew(true);
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        this.moy();
    }

    void moy() {
        this.axhh.aak(this.ovl());
        this.cfyj.ddv(this.ovu() - 1);
        this.cfyj.ddw(this.ovt());
        this.aaa(this.azbh, 0.0f, 0.5f);
        this.aaa(this.azbi, 0.5f, 0.5f);
    }

    private void aaa(SFComponentText sFComponentText, float f, float f2) {
        if (sFComponentText == null) {
            return;
        }
        sFComponentText.ddu((int)((float)this.ovt() * f));
        sFComponentText.ddw((int)((float)this.ovt() * f2));
    }

    @Override
    public void mug() {
        super.mug();
        this.hovered = true;
        this.vcm();
    }

    @Override
    public void muh() {
        super.muh();
        this.hovered = false;
        this.vcm();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.azbk.aed(this.edl, this.edm);
    }
}

