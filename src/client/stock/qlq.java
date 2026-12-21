// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class qlq
implements ndk {
    final /* synthetic */ SFManagerForCharacter cfro;

    public qlq(SFManagerForCharacter sFManagerForCharacter) {
        this.cfro = sFManagerForCharacter;
    }

    @Override
    public void observeEvent() {
        if (this.cfro.oal() != this.cfro.auqj) {
            this.cfro.auqj = this.cfro.oal();
            if (!this.cfro.auqj) {
                this.cfro.clgd = 0L;
            }
            this.cfro.bei(this.cfro.oal());
        }
    }
}

