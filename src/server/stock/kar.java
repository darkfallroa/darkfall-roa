// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class kar
extends eqn {
    public final kxi fcd;

    public kar(kxi kxi2) {
        super(kxi2.ffv.aK, null, "ChatWindow_" + kxi2.ffw, 316, null);
        this.fcd = kxi2;
    }

    @Override
    protected egc jT() {
        return this.fcd.jT();
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        boolean bl2 = this.fcd.a(sFPersistence);
        bl2 = super.a(sFPersistence) || bl2;
        return bl2;
    }

    public boolean alS() {
        return this.hasAttribute(256);
    }
}

