// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class qlr
implements ndk {
    final /* synthetic */ SFManagerForCharacter cfrp;

    public qlr(SFManagerForCharacter sFManagerForCharacter) {
        this.cfrp = sFManagerForCharacter;
    }

    @Override
    public void observeEvent() {
        if (System.currentTimeMillis() < this.cfrp.auqz) {
            this.cfrp.ocl();
        }
    }
}

