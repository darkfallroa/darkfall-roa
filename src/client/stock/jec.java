// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jec
extends jgg {
    public lfr atls;
    private int atlt = -1;
    private lfr atlu;
    private lfr atlv;
    private lfr atlw;
    private lfr atlx;
    private jec atly = this;
    private boolean Initialized;
    private final ndk atlz = new jed(this);
    private final ndk atma = new jee(this);
    private final ndk atmb = new jef(this);
    private final ndk atmc = new jeg(this);
    private final ndk atmd = new jeh(this);
    private final ndk atme = new jei(this);
    private final ndk atmf = new jej(this);

    public jec(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String string2, jeo jeo2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n = 5;
        int n2 = 5;
        int n3 = 115;
        int n4 = 2 + (sFSize.W - (n3 + n) * n2) / 2;
        this.atls = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 2), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brnl.fjh());
        this.aal(this.atls);
        this.atls.bga(true);
        n4 = this.atls.ovt() + this.atls.ovn() + n;
        this.atlw = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 2), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brnm.fjh());
        this.aal(this.atlw);
        this.atlw.bga(this.atlt <= 0);
        n4 = this.atlw.ovt() + this.atlw.ovn() + n;
        this.atlv = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 2), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brnn.fjh());
        this.aal(this.atlv);
        n4 = this.atlv.ovt() + this.atlv.ovn() + n;
        this.atlx = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 2), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brno.fjh());
        this.aal(this.atlx);
        n4 = this.atlx.ovt() + this.atlx.ovn() + n;
        this.atlu = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(n4, 2), new SFSize(n3, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqli.fjh());
        this.aal(this.atlu);
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
    }

    void ntv() {
        this.amkp.mfz().aoft.omb();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    void ntw() {
        jfw jfw2 = this.amkp.mfz().aoft.omr();
        this.atls.bga(true);
        if (jfw2 == null) {
            return;
        }
        if (jfw2.nuy()) {
            this.atls.bga(false);
        }
    }

    void ntx() {
        int n = this.nvk().mfz().aoft.omq();
        if (n == this.atlt) {
            return;
        }
        this.atlt = n;
        this.atlw.bga(this.atlt <= 0);
    }

    void nty() {
        this.nvk().antn.aaa(null, SFIObserverForItemsMarket$Type.Buy);
    }

    private void bal(boolean bl) {
        this.atlw.pti().aaa(bl, this.atme);
        this.atls.pti().aaa(bl, this.atmf);
        this.atlv.pti().aaa(bl, this.atmd);
        this.atlu.pti().aaa(bl, this.atmc);
        this.atlx.pti().aaa(bl, this.atlz);
        this.amkp.mfz().aoft.olv().aaa(bl, this.atmb);
        this.amkp.mfz().aoft.olw().aaa(bl, this.atma);
    }
}

