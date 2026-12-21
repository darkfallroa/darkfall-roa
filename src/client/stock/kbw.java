// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

public class kbw
implements ndk {
    public final SFComponent axmn;
    public final ndk axmo;

    public kbw(SFComponent sFComponent, ndk ndk2) {
        this.axmn = sFComponent;
        this.axmo = ndk2;
        this.bdb(true);
    }

    @Override
    public void observeEvent() {
        this.bdb(false);
        if (this.axmo != null) {
            this.axmo.observeEvent();
        }
    }

    private void bdb(boolean bl) {
        this.axmn.oux().aaa(bl, this);
    }
}

