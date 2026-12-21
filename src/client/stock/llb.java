// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class llb
implements ndf {
    static final /* synthetic */ boolean bdao;
    final /* synthetic */ lkv bdap;

    llb(lkv lkv2) {
        this.bdap = lkv2;
    }

    public final void acf(SFMessageBase sFMessageBase) {
        if (!bdao && !this.bdap.Initialized) {
            throw new AssertionError();
        }
        if (!bdao && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!bdao && sFMessageBase.ess() == null) {
            throw new AssertionError();
        }
        if (!bdao && sFMessageBase.aej() != null) {
            throw new AssertionError();
        }
        sFMessageBase.aal(this.bdap.bczm);
        this.bdap.bdaf.abn(sFMessageBase);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.acf((SFMessageBase)object);
    }

    static {
        bdao = !lkv.class.desiredAssertionStatus();
    }
}

