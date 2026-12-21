// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleOwnerType;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleType;

class jql
implements ndf {
    final /* synthetic */ jqk avng;

    jql(jqk jqk2) {
        this.avng = jqk2;
    }

    public void aab(esv esv2) {
        if (esv2.afyx.length > 0) {
            this.avng.drc = esv2.drc;
            this.avng.drd = esv2.drd;
            this.avng.avnd.clear();
            this.avng.avnd.put(-1, new adg(0, "None", SFDarkfallConstants$TitleType.PREFIX, -1, SFDarkfallConstants$TitleOwnerType.ANY));
            this.avng.avnd.put(0, new adg(0, "None", SFDarkfallConstants$TitleType.SUFFIX, -1, SFDarkfallConstants$TitleOwnerType.ANY));
            for (int i = 0; i < esv2.afyx.length; ++i) {
                this.avng.avnd.put(esv2.afyx[i], new adg(esv2.afyx[i], esv2.afyy[i], SFDarkfallConstants$TitleType.values()[esv2.afyz[i]], -1, SFDarkfallConstants$TitleOwnerType.ANY));
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((esv)object);
    }
}

