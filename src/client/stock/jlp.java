// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jlp
implements ndf {
    final /* synthetic */ SFManagerForCharacter auth;

    public jlp(SFManagerForCharacter sFManagerForCharacter) {
        this.auth = sFManagerForCharacter;
    }

    public void aad(hfr hfr2) {
        afm[] afmArray = hfr2.caq;
        SFGUID sFGUID = hfr2.aej();
        for (int i = 0; i < afmArray.length; ++i) {
            afm afm2 = afmArray[i];
            if (afm2 != null && afm2.getType() >= 4103 && afm2.getType() <= 4113) {
                nhv.aav(3, "SFManagerForCharacter", "wiretap initial mastery value: " + afm2.anh() + " = " + String.valueOf(afm2.anl()));
            }
            this.auth.aaa(sFGUID, afm2);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aad((hfr)object);
    }
}

