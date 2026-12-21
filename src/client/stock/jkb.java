// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkb
implements ndf {
    final /* synthetic */ SFManagerForCharacter aurp;

    public jkb(SFManagerForCharacter sFManagerForCharacter) {
        this.aurp = sFManagerForCharacter;
    }

    public void aad(gpx gpx2) {
        if (gpx2.getType() == gpx.ajoi) {
            this.aurp.odu();
        } else {
            SFManagerForCharacter.aumf.bro("Received SFSessionSkinMessage with invalid Type");
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aad((gpx)object);
    }
}

