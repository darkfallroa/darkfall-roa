// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgz
extends jgg {
    public lfr atup;
    private lfr atlu;
    jhb atvi;
    private boolean Initialized;
    private ndk atmc;
    private final ndk atvj = new jha(this);

    public jgz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jhb jhb2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atmc = ndk2;
        this.atvi = jhb2;
        int n = 5;
        int n2 = 2;
        int n3 = 120;
        int n4 = 2 + (sFSize.W - (n3 + n) * n2) / 2;
        this.atup = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 12), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, this.atvi.nwj() ? nfb.brov.fjh() : nfb.brou.fjh());
        this.aal(this.atup);
        this.atup.bga(true);
        n4 = this.atup.ovt() + this.atup.ovn() + n;
        this.atlu = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 12), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brow.fjh());
        this.aal(this.atlu);
        this.atlu.bga(false);
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
    }

    @Override
    public void lzw() {
        int n = 5;
        int n2 = 2;
        int n3 = 120;
        int n4 = (this.ovt() - (n3 + n) * n2) / 2 - 10;
        this.atup.ahl(n4, this.atup.ovo());
        n4 = this.atup.ovt() + this.atup.ovn() + n;
        this.atlu.ahl(n4, this.atlu.ovo());
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    private void bal(boolean bl) {
        this.atlu.pti().aaa(bl, this.atmc);
        this.atup.pti().aaa(bl, this.atvj);
    }
}

