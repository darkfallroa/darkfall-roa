// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class jhh
extends kay {
    private SFComponentText atwy;

    public jhh(jhb jhb2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, String string2) {
        super(kbr2, string, sFPoint, sFSize);
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, ((SFGuiDarkfall)this.axfv).awtk.awmg);
        this.aal(kvo2);
        kvo2.abw(new SFColorRGBA(0.5f, 0.5f, 0.5f, 0.75f));
        this.atwy = new SFComponentText(this.axfv, null, SFPoint.ZERO, new SFSize(this.ovt(), 30), ((SFGuiDarkfall)this.axfv).annu, string2);
        this.atwy.ahl(0, this.ovu() / 2 - this.atwy.ovu() / 2);
        this.aal(this.atwy);
    }

    public void setText(String string) {
        this.atwy.bdx(string);
    }
}

