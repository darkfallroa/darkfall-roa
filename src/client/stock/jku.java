// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jku
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausi;

    public jku(SFManagerForCharacter sFManagerForCharacter) {
        this.ausi = sFManagerForCharacter;
    }

    public void aab(fam fam2) {
        this.ausi.auoa = fam2.agos != null ? fam2.agos : new SFGUID[]{};
        this.ausi.auob = fam2.agmb != null ? fam2.agmb : new String[]{};
        this.ausi.auoc = fam2.agmc != null ? fam2.agmc : new String[]{};
        this.ausi.auod = fam2.agot;
        this.ausi.vty();
        this.ausi.aunz.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fam)object);
    }
}

