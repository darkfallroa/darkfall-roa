// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jka
implements ndk {
    final /* synthetic */ SFManagerForCharacter auro;

    public jka(SFManagerForCharacter sFManagerForCharacter) {
        this.auro = sFManagerForCharacter;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.auro.auoh.pcu();
        kuw kuw2 = kup2.poq();
        this.auro.auoh = null;
        if (kuw2 == SFManagerForCharacter.auoj) {
            nsf.sum().shutdown();
        }
    }
}

