// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class btg
extends ffl {
    private boolean Initialized;

    public btg(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, lzf lzf2, hcz hcz2) {
        super(bcs2, string, sFPoint, sFSize, bcs2.kES, false, false);
        this.b(new bgu(bcs2, lzf2, fti.gSc, eab.eRK, hcz2));
        this.b(new bgu(bcs2, lzf2, fti.gSd, eab.eRL, hcz2));
        this.b(new bgu(bcs2, lzf2, fti.gSb, eab.eRJ, hcz2));
        this.b(new bgu(bcs2, lzf2, fti.gSe, eab.eRM, hcz2));
        this.b(new bgu(bcs2, lzf2, fti.gSh, eab.eRP, hcz2));
        if (hip.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.b(new bgu(bcs2, lzf2, fti.gSf, eab.eRN, hcz2));
        }
        if (this.hPn.getTabCount() > 0) {
            this.hPn.g(0, false);
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private void d(boolean bl2) {
        kax.nt(bl2);
    }
}

