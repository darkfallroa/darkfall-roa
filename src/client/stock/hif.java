// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;

class hif
implements ndk {
    private int akyg;
    private ldp alcb;
    static final /* synthetic */ boolean alcc;
    final /* synthetic */ hib alcd;

    hif(hib hib2, int n) {
        this.alcd = hib2;
        this.akyg = n;
        if (!alcc && this.akyg == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void observeEvent() {
        if (!alcc && this.alcb == null) {
            throw new AssertionError();
        }
        adu[] aduArray = new adu[1];
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.ats);
        adu2.aad(Float.valueOf((float)this.alcb.puv()));
        aduArray[0] = adu2;
        if (this.alcd.abf) {
            // empty if block
        }
        etk etk2 = (etk)this.alcd.bcbv.bcar.btqa.atl(14341);
        etk2.cjw(this.akyg);
        etk2.aab(aduArray);
        etk2.bfa(net.bpgp);
        this.alcd.bcbv.bcar.btqb.aah(etk2);
    }

    public void aaa(ldp ldp2) {
        this.alcb = ldp2;
    }

    static {
        alcc = !hib.class.desiredAssertionStatus();
    }
}

