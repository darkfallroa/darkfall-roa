// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kps
extends kpv {
    public final lgq azot;
    private final ndk azou = new kpt(this);
    private boolean Initialized;

    public kps(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kpz kpz2, lgq lgq2, kbf[] kbfArray) {
        super(kbr2, string, sFPoint, sFSize, kpz2, kbfArray);
        this.azot = lgq2;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    private void bat(boolean bl) {
        this.azot.mih().aaa(bl, this.azou);
    }
}

