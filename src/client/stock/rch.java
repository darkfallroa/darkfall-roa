// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class rch
implements ndf {
    final /* synthetic */ SFManagerForCharacter cvjm;

    public rch(SFManagerForCharacter sFManagerForCharacter) {
        this.cvjm = sFManagerForCharacter;
    }

    public void aaa(fcw fcw2) {
        if (this.cvjm.clga == null) {
            return;
        }
        this.cvjm.clfz.add(this.cvjm.clga);
        this.cvjm.clga = null;
        this.cvjm.clgb.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fcw)object);
    }
}

