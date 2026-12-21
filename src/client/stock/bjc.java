// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class bjc
implements ndf {
    static final /* synthetic */ boolean jud;
    final /* synthetic */ bja jue;

    bjc(bja bja2) {
        this.jue = bja2;
    }

    public final void aak(SFMessageBase sFMessageBase) {
        if (!jud && !this.jue.Initialized) {
            throw new AssertionError();
        }
        if (!jud && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!jud && sFMessageBase.ess() == null) {
            throw new AssertionError();
        }
        if (sFMessageBase.aej() == null) {
            if (!jud) {
                throw new AssertionError();
            }
            sFMessageBase.aal(bja.aaa(this.jue));
        }
        if (!jud && sFMessageBase.aej() != bja.aab(this.jue)) {
            throw new AssertionError();
        }
        this.jue.aaj(sFMessageBase);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aak((SFMessageBase)object);
    }

    static {
        jud = !bja.class.desiredAssertionStatus();
    }
}

