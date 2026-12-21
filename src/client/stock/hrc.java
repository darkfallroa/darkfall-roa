// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hrc {
    private final ndk anzo = new hrd(this);
    private final ndk anzp = new hre(this);
    final SFGuiDarkfall anzq;

    public hrc(SFGuiDarkfall sFGuiDarkfall) {
        this.anzq = sFGuiDarkfall;
        this.bal(true);
    }

    public final void mhg() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        jnc jnc2 = this.anzq.mfz().aohf;
        jnc2.oid().aaa(bl, this.anzo);
        jnc2.oie().aaa(bl, this.anzp);
    }
}

