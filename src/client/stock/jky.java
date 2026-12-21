// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jky
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausm;

    public jky(SFManagerForCharacter sFManagerForCharacter) {
        this.ausm = sFManagerForCharacter;
    }

    public void aaa(kvi kvi2) {
        this.ausm.cfrb = kvi2.lms;
        this.ausm.cfrc = kvi2.aglv;
        this.ausm.cfrd = kvi2.abor;
        this.ausm.cfre = kvi2.agn;
        this.ausm.cfrf.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((kvi)object);
    }
}

