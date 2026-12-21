// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

class kqy {
    public SFComponent azsg;
    private final ndk azsh = new kqz(this);
    final /* synthetic */ kqx azsi;

    public kqy(kqx kqx2, SFComponent sFComponent) {
        this.azsi = kqx2;
        this.azsg = sFComponent;
        this.bal(true);
    }

    public void plr() {
        this.bal(false);
        this.azsi.abc(this.azsg);
        this.azsg = null;
    }

    private void bal(boolean bl) {
        this.azsg.oux().aaa(bl, this.azsh);
    }
}

