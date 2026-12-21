// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentPaperdollTab;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iok
extends SFComponentInventory {
    private final ixk argy;
    private boolean Initialized;
    htr argz;

    public iok(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2, htr2, null);
        this.argz = sFGuiDarkfall.mfz().aofz.aums;
        this.argy = new ixk(this.nde(), "", new SFPoint(-8, 0), new SFSize(571, 710), this.nde().axco, false, false);
        this.argy.aaa((kag)new iol(this, lbb2));
        this.argy.aaa((kag)new iom(this));
        this.aal((SFComponent)this.argy);
        this.argy.czy(0);
    }

    public final lfl ydz() {
        return this.argy.frr(1);
    }

    public final boolean yea() {
        return this.argy.oxr() instanceof lcd;
    }

    public final void aax(hsc hsc2) {
        if (hsc2 != null && this.argy.oxr() instanceof kui) {
            ((kui)this.argy.oxr()).aab(hsc2);
        }
    }

    public final void aab(SFComponentPaperdollTab.QuestTrimTarget questTrimTarget, boolean bl) {
        if (this.argy.oxr() instanceof kui) {
            ((kui)this.argy.oxr()).aab(questTrimTarget, bl);
        }
    }

    public final void nfd() {
        if (this.argy.oxr() instanceof lbi) {
            ((lbi)this.argy.oxr()).kfg();
        }
    }

    public final void nfe() {
        if (this.argy.oxr() instanceof kui) {
            ((kui)this.argy.oxr()).pnr();
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void ndd() {
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        return false;
    }

    @Override
    public void bcd(boolean bl) {
    }

    @Override
    public boolean aab(hsc hsc2, SFPoint sFPoint) {
        return false;
    }

    @Override
    public boolean cww(int n) {
        if (this.argy.oxr() != null) {
            return this.argy.oxr().ddz(n);
        }
        return true;
    }

    private void ahp(boolean bl) {
    }
}

