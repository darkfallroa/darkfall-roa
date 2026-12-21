// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ijb
extends ixk {
    private boolean Initialized;
    public static final int cksr = 3;

    public ijb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lmr lmr2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axco, false, false);
        this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.bdbk, nfb.bqmc, ndk2));
        this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.bdbl, nfb.bqmd, ndk2));
        this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.bdbj, nfb.bqmb, ndk2));
        this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.bdbm, nfb.bqme, ndk2));
        this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.cxcy, nfb.cxjo, ndk2));
        this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.bdbp, nfb.bqmh, ndk2));
        if (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.aaa(new ijc(sFGuiDarkfall, lmr2, lll.bdbn, nfb.bqmf, ndk2));
        }
        if (this.banq.pqi() > 0) {
            this.banq.abp(0, false);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private void bal(boolean bl) {
        nfe.bpc(bl);
    }
}

