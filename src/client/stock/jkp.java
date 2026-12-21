// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkp
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausd;

    public jkp(SFManagerForCharacter sFManagerForCharacter) {
        this.ausd = sFManagerForCharacter;
    }

    public void aaj(fah fah2) {
        switch (fah2.hqo()) {
            case -4: {
                this.ausd.aag(fah2);
                break;
            }
            default: {
                this.ausd.aab(fah2);
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaj((fah)object);
    }
}

