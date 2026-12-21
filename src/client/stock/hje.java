// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;

class hje
implements ndk {
    static final /* synthetic */ boolean alhb;
    final /* synthetic */ hjd alhc;

    hje(hjd hjd2) {
        this.alhc = hjd2;
    }

    @Override
    public final void observeEvent() {
        if (!alhb && !this.alhc.Initialized) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.alhc.albd.pcu();
        kuw kuw2 = kup2.poq();
        if (kuw2 == hjd.algy) {
            etk etk2 = (etk)this.alhc.lwp().bcbv.bcar.btqa.atl(14341);
            etk2.cjw(2308);
            etk2.bfa(net.bpgp);
            adu adu2 = new adu();
            adu2.aaa(SFCharacterCreatorStateConstants.atw);
            adu2.aad(this.alhc.algs.getBindstoneName());
            etk2.aab(new adu[]{adu2});
            this.alhc.lwp().bcbv.bcar.btqb.aah(etk2);
        }
        this.alhc.albd = null;
    }

    static {
        alhb = !hjd.class.desiredAssertionStatus();
    }
}

