// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iif
extends kay {
    private final ndk aqjo = new iig(this);
    private boolean Initialized;

    public iif(SFGuiDarkfall sFGuiDarkfall, String string) {
        this(sFGuiDarkfall, string, sFGuiDarkfall.annr.amsk);
    }

    public iif(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, iif.aaa(sFGuiDarkfall, sFSize), sFSize);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    protected final SFGuiDarkfall nal() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nam() {
        return this.nal().mfz();
    }

    void moy() {
        SFSize sFSize = this.ovl();
        SFPoint sFPoint = iif.aaa(this.nal(), sFSize);
        this.abk(sFPoint);
    }

    private static SFPoint aaa(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        int n = SFDarkfallConfig.sab();
        int n2 = SFDarkfallConfig.sac();
        return new SFPoint((n - sFSize.W) / 2, (n2 - sFSize.H) / 2);
    }

    private void bal(boolean bl) {
        this.nam().bcaq.pwv().aaa(bl, this.aqjo);
    }
}

