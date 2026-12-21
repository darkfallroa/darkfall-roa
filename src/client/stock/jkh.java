// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkh
implements ndf {
    final /* synthetic */ SFManagerForCharacter aurv;

    public jkh(SFManagerForCharacter sFManagerForCharacter) {
        this.aurv = sFManagerForCharacter;
    }

    public void aab(ezp ezp2) {
        if (ezp2.kui() == 0) {
            this.aurv.oct();
        } else {
            this.aurv.ciyq = null;
        }
        this.aurv.clfy.abt(ezp2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((ezp)object);
    }
}

