// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;

class hip
implements ndk {
    private int akyg;
    private ldy alfd;
    static final /* synthetic */ boolean alfe;
    final /* synthetic */ him alff;

    hip(him him2, int n) {
        this.alff = him2;
        this.akyg = n;
        if (!alfe && this.akyg == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void observeEvent() {
        if (!alfe && this.alfd == null) {
            throw new AssertionError();
        }
        adu[] aduArray = new adu[2];
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.att);
        adu2.aad(this.alfd.pvg());
        aduArray[0] = adu2;
        adu adu3 = new adu();
        adu3.aaa(SFCharacterCreatorStateConstants.ats);
        adu3.aad(this.alfd.puv());
        aduArray[1] = adu3;
        etk etk2 = (etk)((hib)this.alff.axfv).bcbv.bcar.btqa.atl(14341);
        etk2.cjw(this.akyg);
        etk2.aab(aduArray);
        etk2.bfa(net.bpgp);
        ((hib)this.alff.axfv).bcbv.bcar.btqb.aah(etk2);
    }

    public void aaa(ldy ldy2) {
        this.alfd = ldy2;
    }

    static {
        alfe = !him.class.desiredAssertionStatus();
    }
}

