// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jlq
implements ndf {
    final /* synthetic */ SFManagerForCharacter auti;

    public jlq(SFManagerForCharacter sFManagerForCharacter) {
        this.auti = sFManagerForCharacter;
    }

    public void aaa(est est2) {
        for (afu afu2 : est2.afyw) {
            if (afu2 == null) continue;
            SFManagerForCharacter.aaa(afu2, this.auti.auoo, this.auti.auon, SFManagerForCharacter.aumh);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((est)object);
    }
}

