// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkw
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausk;

    public jkw(SFManagerForCharacter sFManagerForCharacter) {
        this.ausk = sFManagerForCharacter;
    }

    public void aaa(esk esk2) {
        hsf hsf2;
        hsf hsf3 = hsf2 = esk2.afyf == null ? null : this.ausk.auml.avfe.bkc(esk2.afyf);
        if (nle.aaj(hsf2, this.ausk.auqm)) {
            return;
        }
        this.ausk.auqm = hsf2;
        if (this.ausk.auol) {
            this.ausk.auol = false;
            if (this.ausk.auqm != null) {
                this.ausk.aumz.say();
            }
        }
        this.ausk.aumy.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((esk)object);
    }
}

