// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class hhi
implements ndf {
    static final /* synthetic */ boolean akwz;
    final /* synthetic */ hhd akxa;

    hhi(hhd hhd2) {
        this.akxa = hhd2;
    }

    public final void aby(SFMessageBase sFMessageBase) {
        if (!akwz && !this.akxa.Initialized) {
            throw new AssertionError();
        }
        if (!akwz && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!akwz && sFMessageBase.ess() == null) {
            throw new AssertionError();
        }
        if (sFMessageBase.aej() == null) {
            sFMessageBase.aal(this.akxa.akvp);
        }
        if (!akwz && sFMessageBase.aej() != this.akxa.akvp) {
            throw new AssertionError();
        }
        if (sFMessageBase.kov() == 11520) {
            this.akxa.aab((fya)sFMessageBase);
        } else {
            this.akxa.abx(sFMessageBase);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aby((SFMessageBase)object);
    }

    static {
        akwz = !hhd.class.desiredAssertionStatus();
    }
}

