// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class icg
extends SFComponentText {
    public final boolean apoj;
    private kwy apok = null;
    private kwy apol = null;
    private SFColorRGBA apom = null;

    public icg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, kwy2, string2);
        this.apok = kwy2;
        this.apoj = bl;
        if (this.apoj && kwy2 instanceof kxa) {
            this.apol = new kxa(kwy2.bapz, SFColorRGBA.BRIGHT_WHITE, ((kxa)kwy2).baqd, ((kxa)kwy2).baqe);
        }
    }

    @Override
    public void mug() {
        super.mug();
        if (!this.apoj) {
            return;
        }
        this.aab(this.apol);
        this.apom = this.pof();
        this.abw(SFColorRGBA.BRIGHT_WHITE);
    }

    @Override
    public void muh() {
        super.muh();
        if (!this.apoj) {
            return;
        }
        this.aab(this.apok);
        if (this.apom != null) {
            this.abw(this.apom);
        }
    }

    @Override
    public void lyq() {
        super.lyq();
        if (!this.apoj) {
            return;
        }
        if (!this.axfv.paf()) {
            ((SFGuiDarkfall)this.axfv).anur.anyj.baa(this.pqo());
        }
    }

    @Override
    public void lyr() {
        if (this.apoj && !this.axfv.pag()) {
            ((SFGuiDarkfall)this.axfv).anur.anyj.bab(this.pqo());
        }
    }
}

