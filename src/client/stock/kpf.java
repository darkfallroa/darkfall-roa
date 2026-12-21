// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kpf
extends koq {
    private boolean Initialized;
    private kpg aznl;

    public kpf(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, koy koy2, boolean bl, boolean bl2, boolean bl3, boolean bl4, ndk ndk2, String string2) {
        super(kbr2, string, sFPoint, sFSize, koy2, bl, bl2, bl3, bl4, ndk2, string2);
    }

    public final void aaa(kpg kpg2) {
        assert (kpg2 != null);
        assert (!this.Initialized);
        assert (this.aznl == null);
        this.aznl = kpg2;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        assert (this.aznl != null);
        this.Initialized = true;
        super.cnd();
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
    protected boolean pkt() {
        return this.aznl.man();
    }

    @Override
    protected boolean mbt() {
        if (this.aznl == null) {
            return false;
        }
        return this.aznl.isValid();
    }

    @Override
    protected boolean mbs() {
        return this.aznl.mao();
    }

    @Override
    protected void mbq() {
        this.aznl.mak();
    }

    @Override
    protected void pku() {
        this.aznl.mal();
    }

    @Override
    protected void mbr() {
        this.aznl.mam();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

