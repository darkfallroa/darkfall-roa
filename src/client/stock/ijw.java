// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gui.framework.components.SFComponentText;

class ijw
implements ndk {
    private final int aqom;
    ldy alfd;
    SFComponentText aqon;
    lft aqoj;
    private boolean aqoo = false;
    private final SFPaperdollConstants$LayerTypes aqop;
    static final /* synthetic */ boolean aqoq;
    final /* synthetic */ ijo aqor;

    ijw(ijo ijo2, int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.aqor = ijo2;
        this.aqom = n;
        if (!aqoq && this.aqom == 0) {
            throw new AssertionError();
        }
        this.aqop = sFPaperdollConstants$LayerTypes;
    }

    @Override
    public final void observeEvent() {
        if (!aqoq && this.alfd == null) {
            throw new AssertionError();
        }
        this.aqoo = true;
        this.aqor.aaa(this.aqom, -1, this.alfd.pvg());
        this.aqor.nbc();
    }

    public boolean nbh() {
        return this.aqoo;
    }

    public void reset() {
        cpe cpe2 = (cpe)this.aqor.aqnu.get((Object)this.aqop);
        if (cpe2 == null) {
            return;
        }
        this.alfd.acb(cpe2.Color);
        cpe2.Color = this.alfd.pvg();
        this.aqoo = false;
        this.nbf();
    }

    public void nbf() {
        float f;
        if (this.aqor.aqnu == null) {
            return;
        }
        cpe cpe2 = (cpe)this.aqor.aqnu.get((Object)this.aqop);
        if (cpe2 != null && this.alfd.pvg().equals(cpe2.Color)) {
            f = 0.0f;
            this.aqoj.bga(true);
        } else {
            f = 150.0f;
            this.aqoj.bga(false);
        }
        nlv nlv2 = new nlv(f);
        this.aqon.bdx(((nlg)nlv2).fjh());
    }

    public void aaa(ldy ldy2) {
        this.alfd = ldy2;
    }

    static {
        aqoq = !ijo.class.desiredAssertionStatus();
    }
}

