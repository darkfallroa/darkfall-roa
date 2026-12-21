// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.util.SFGUID;

public class bgr
extends cgf
implements bgq {
    private final SFGUID jjq;

    public bgr(SFGUID sFGUID) {
        this.jjq = sFGUID;
    }

    @Override
    public void aaj(adi adi2) {
        boolean bl = SFDarkfallAlignmentRules.aaa(adi2);
        boolean bl2 = !bl && SFDarkfallAlignmentRules.aae(adi2);
        this.aaa(bl, bl2, this.jjq);
        if (!bl && !bl2) {
            this.aak(adi2);
        }
        this.bkz();
    }

    private void aaa(boolean bl, boolean bl2, SFGUID sFGUID) {
        elz elz2 = (elz)this.MessageDelegator.aap(23312, this.getGUID(), sFGUID);
        elz2.afoa = bl;
        elz2.afob = bl2;
        this.MessageDelegator.abd(elz2);
    }

    private void aak(adi adi2) {
        emf emf2 = (emf)this.MessageDelegator.aap(23310, this.getGUID(), adi2.adi());
        emf2.afoo = adi2.adi();
        emf2.afon = adi2.adj();
        this.MessageDelegator.abd(emf2);
    }

    private void bkz() {
        this.MessageDelegator.aoi(this.GUID);
        this.MessageDelegator.bel(this.GUID);
    }
}

