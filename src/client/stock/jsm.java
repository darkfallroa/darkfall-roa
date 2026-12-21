// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.util.SFPersistence;

public class jsm
extends hpd {
    public final hze avuf;

    public jsm(hze hze2) {
        super(hze2.apfn.apde, null, "ChatWindow_" + hze2.apfm, 316, null);
        this.avuf = hze2;
    }

    @Override
    protected hus mfr() {
        return this.avuf.mfr();
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = this.avuf.aac(sFPersistence);
        bl = super.aac(sFPersistence) || bl;
        return bl;
    }

    public boolean org() {
        return this.cxe(256);
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.CHAT.triggerEvent();
    }
}

